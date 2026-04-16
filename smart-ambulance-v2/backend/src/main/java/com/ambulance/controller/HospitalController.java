package com.ambulance.controller;

import com.ambulance.repository.HospitalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    private final HospitalRepository hospitalRepo;

    public HospitalController(HospitalRepository hospitalRepo) {
        this.hospitalRepo = hospitalRepo;
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(hospitalRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return hospitalRepo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/beds")
    public ResponseEntity<?> updateBeds(@PathVariable Long id,
                                        @RequestBody Map<String, Integer> body) {
        return hospitalRepo.findById(id).map(h -> {
            h.setAvailableBeds(body.get("availableBeds"));
            return ResponseEntity.ok(hospitalRepo.save(h));
        }).orElse(ResponseEntity.notFound().build());
    }
}
