package com.ambulance.service;

import com.ambulance.model.Ambulance;
import com.ambulance.model.EmergencyRequest;
import com.ambulance.repository.AmbulanceRepository;
import com.ambulance.repository.EmergencyRequestRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class LocationSimulatorService {

    private static final double STEP = 0.0005; // ~50 metres per tick

    private final EmergencyRequestRepository requestRepo;
    private final AmbulanceRepository ambulanceRepo;

    public LocationSimulatorService(EmergencyRequestRepository requestRepo,
                                    AmbulanceRepository ambulanceRepo) {
        this.requestRepo = requestRepo;
        this.ambulanceRepo = ambulanceRepo;
    }

    @Scheduled(fixedDelay = 4000)
    @Transactional
    public void simulateMovement() {
        List<EmergencyRequest> active = new ArrayList<>();
        active.addAll(requestRepo.findByStatus(EmergencyRequest.Status.ASSIGNED));
        active.addAll(requestRepo.findByStatus(EmergencyRequest.Status.ON_THE_WAY));

        for (EmergencyRequest req : active) {
            if (req.getAmbulance() == null) continue;

            Ambulance amb = req.getAmbulance();
            double dLat = req.getLat() - amb.getLat();
            double dLng = req.getLng() - amb.getLng();
            double dist = Math.sqrt(dLat * dLat + dLng * dLng);

            if (dist < 0.001) {
                req.setStatus(EmergencyRequest.Status.ARRIVED);
                requestRepo.save(req);
            } else {
                double ratio = STEP / dist;
                amb.setLat(amb.getLat() + dLat * ratio);
                amb.setLng(amb.getLng() + dLng * ratio);
                ambulanceRepo.save(amb);
            }
        }
    }
}
