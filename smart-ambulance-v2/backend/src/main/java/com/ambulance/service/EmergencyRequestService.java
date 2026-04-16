package com.ambulance.service;

import com.ambulance.model.*;
import com.ambulance.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmergencyRequestService {

    private final EmergencyRequestRepository requestRepo;
    private final AmbulanceRepository ambulanceRepo;
    private final HospitalRepository hospitalRepo;
    private final DispatchService dispatchService;

    public EmergencyRequestService(EmergencyRequestRepository requestRepo,
                                   AmbulanceRepository ambulanceRepo,
                                   HospitalRepository hospitalRepo,
                                   DispatchService dispatchService) {
        this.requestRepo = requestRepo;
        this.ambulanceRepo = ambulanceRepo;
        this.hospitalRepo = hospitalRepo;
        this.dispatchService = dispatchService;
    }

    @Transactional
    public EmergencyRequest createRequest(EmergencyRequest request) {
        request.setStatus(EmergencyRequest.Status.PENDING);

        List<Ambulance> available = ambulanceRepo.findByStatus(Ambulance.Status.AVAILABLE);
        Optional<Ambulance> nearest = dispatchService.findNearestAmbulance(
                request.getLat(), request.getLng(), available);

        if (nearest.isPresent()) {
            Ambulance ambulance = nearest.get();
            ambulance.setStatus(Ambulance.Status.BUSY);
            ambulanceRepo.save(ambulance);
            request.setAmbulance(ambulance);
            request.setStatus(EmergencyRequest.Status.ASSIGNED);
        }

        List<Hospital> hospitals = hospitalRepo.findByAvailableBedsGreaterThan(0);
        dispatchService.findNearestHospital(request.getLat(), request.getLng(), hospitals)
                       .ifPresent(request::setHospital);

        return requestRepo.save(request);
    }

    public List<EmergencyRequest> getAllRequests() {
        return requestRepo.findAllByOrderByCreatedAtDesc();
    }

    public List<EmergencyRequest> getRequestsByPatient(Long patientId) {
        return requestRepo.findByPatientIdOrderByCreatedAtDesc(patientId);
    }

    public List<EmergencyRequest> getRequestsByAmbulanceDriver(Long driverId) {
        return requestRepo.findByAmbulanceDriverIdOrderByCreatedAtDesc(driverId);
    }

    public List<EmergencyRequest> getRequestsByHospital(Long hospitalId) {
        return requestRepo.findByHospitalIdOrderByCreatedAtDesc(hospitalId);
    }

    @Transactional
    public EmergencyRequest updateStatus(Long requestId, EmergencyRequest.Status newStatus) {
        EmergencyRequest req = requestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        req.setStatus(newStatus);
        if (newStatus == EmergencyRequest.Status.COMPLETED && req.getAmbulance() != null) {
            Ambulance amb = req.getAmbulance();
            amb.setStatus(Ambulance.Status.AVAILABLE);
            ambulanceRepo.save(amb);
        }
        return requestRepo.save(req);
    }

    public Optional<EmergencyRequest> getById(Long id) {
        return requestRepo.findById(id);
    }
}
