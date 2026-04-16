package com.ambulance.controller;

import com.ambulance.model.Ambulance;
import com.ambulance.model.User;
import com.ambulance.repository.AmbulanceRepository;
import com.ambulance.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ambulances")
public class AmbulanceController {

    private final AmbulanceRepository ambulanceRepo;
    private final UserRepository userRepository;

    public AmbulanceController(AmbulanceRepository ambulanceRepo, UserRepository userRepository) {
        this.ambulanceRepo = ambulanceRepo;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<Ambulance>> getAll() {
        return ResponseEntity.ok(ambulanceRepo.findAll());
    }

    @GetMapping("/available")
    public ResponseEntity<List<Ambulance>> getAvailable() {
        return ResponseEntity.ok(ambulanceRepo.findByStatus(Ambulance.Status.AVAILABLE));
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyAmbulance(Authentication auth) {
        User driver = userRepository.findByEmail(auth.getName()).orElseThrow();
        return ambulanceRepo.findByDriverId(driver.getId())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody Map<String, String> body) {
        return ambulanceRepo.findById(id).map(amb -> {
            amb.setStatus(Ambulance.Status.valueOf(body.get("status").toUpperCase()));
            return ResponseEntity.ok(ambulanceRepo.save(amb));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/location")
    public ResponseEntity<?> updateLocation(@PathVariable Long id,
                                            @RequestBody Map<String, Double> body) {
        return ambulanceRepo.findById(id).map(amb -> {
            amb.setLat(body.get("lat"));
            amb.setLng(body.get("lng"));
            return ResponseEntity.ok(ambulanceRepo.save(amb));
        }).orElse(ResponseEntity.notFound().build());
    }
}
