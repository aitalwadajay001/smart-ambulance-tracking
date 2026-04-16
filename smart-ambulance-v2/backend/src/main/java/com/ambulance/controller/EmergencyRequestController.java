package com.ambulance.controller;

import com.ambulance.model.EmergencyRequest;
import com.ambulance.model.User;
import com.ambulance.repository.UserRepository;
import com.ambulance.service.DispatchService;
import com.ambulance.service.EmergencyRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
public class EmergencyRequestController {

    private final EmergencyRequestService requestService;
    private final UserRepository userRepository;
    private final DispatchService dispatchService;

    public EmergencyRequestController(EmergencyRequestService requestService,
                                      UserRepository userRepository,
                                      DispatchService dispatchService) {
        this.requestService = requestService;
        this.userRepository = userRepository;
        this.dispatchService = dispatchService;
    }

    @PostMapping
    public ResponseEntity<?> createRequest(@RequestBody Map<String, Object> body,
                                           Authentication auth) {
        User patient = userRepository.findByEmail(auth.getName()).orElseThrow();
        EmergencyRequest req = new EmergencyRequest();
        req.setPatient(patient);
        req.setPatientName(body.getOrDefault("patientName", patient.getName()).toString());
        req.setPatientPhone(body.getOrDefault("patientPhone", patient.getPhone() != null ? patient.getPhone() : "").toString());
        req.setLocation(body.get("location").toString());
        req.setLat(Double.parseDouble(body.get("lat").toString()));
        req.setLng(Double.parseDouble(body.get("lng").toString()));
        req.setDescription(body.getOrDefault("description", "").toString());
        req.setEmergencyLevel(EmergencyRequest.EmergencyLevel.valueOf(
                body.getOrDefault("emergencyLevel", "MEDIUM").toString().toUpperCase()));
        return ResponseEntity.ok(requestService.createRequest(req));
    }

    @GetMapping("/my")
    public ResponseEntity<List<EmergencyRequest>> getMyRequests(Authentication auth) {
        User patient = userRepository.findByEmail(auth.getName()).orElseThrow();
        return ResponseEntity.ok(requestService.getRequestsByPatient(patient.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRequest(@PathVariable Long id) {
        return requestService.getById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody Map<String, String> body) {
        EmergencyRequest.Status status = EmergencyRequest.Status.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(requestService.updateStatus(id, status));
    }

    @GetMapping("/{id}/eta")
    public ResponseEntity<?> getEta(@PathVariable Long id) {
        return requestService.getById(id).map(req -> {
            if (req.getAmbulance() == null)
                return ResponseEntity.ok(Map.of("eta", -1, "message", "No ambulance assigned"));
            int eta = dispatchService.calculateEtaMinutes(
                    req.getAmbulance().getLat(), req.getAmbulance().getLng(),
                    req.getLat(), req.getLng());
            return ResponseEntity.ok(Map.of("eta", eta, "message", eta + " minutes"));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/driver/assigned")
    public ResponseEntity<?> getDriverRequests(Authentication auth) {
        User driver = userRepository.findByEmail(auth.getName()).orElseThrow();
        return ResponseEntity.ok(requestService.getRequestsByAmbulanceDriver(driver.getId()));
    }

    @GetMapping("/hospital/incoming")
    public ResponseEntity<?> getHospitalRequests(Authentication auth) {
        User hospitalUser = userRepository.findByEmail(auth.getName()).orElseThrow();
        return ResponseEntity.ok(requestService.getRequestsByHospital(hospitalUser.getId()));
    }
}
