package com.ambulance.controller;

import com.ambulance.model.Ambulance;
import com.ambulance.model.EmergencyRequest;
import com.ambulance.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final EmergencyRequestRepository requestRepo;
    private final AmbulanceRepository ambulanceRepo;
    private final HospitalRepository hospitalRepo;
    private final UserRepository userRepo;

    public AdminController(EmergencyRequestRepository requestRepo,
                           AmbulanceRepository ambulanceRepo,
                           HospitalRepository hospitalRepo,
                           UserRepository userRepo) {
        this.requestRepo = requestRepo;
        this.ambulanceRepo = ambulanceRepo;
        this.hospitalRepo = hospitalRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        return ResponseEntity.ok(Map.of(
                "totalRequests",      requestRepo.count(),
                "pendingRequests",    requestRepo.findByStatus(EmergencyRequest.Status.PENDING).size(),
                "activeRequests",     requestRepo.findByStatus(EmergencyRequest.Status.ON_THE_WAY).size()
                                      + requestRepo.findByStatus(EmergencyRequest.Status.ASSIGNED).size(),
                "availableAmbulances",ambulanceRepo.findByStatus(Ambulance.Status.AVAILABLE).size(),
                "totalAmbulances",    ambulanceRepo.count(),
                "totalHospitals",     hospitalRepo.count(),
                "totalUsers",         userRepo.count()
        ));
    }

    @GetMapping("/requests")
    public ResponseEntity<?> getAllRequests() {
        return ResponseEntity.ok(requestRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/ambulances")
    public ResponseEntity<?> getAllAmbulances() {
        return ResponseEntity.ok(ambulanceRepo.findAll());
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userRepo.findAll());
    }
}
