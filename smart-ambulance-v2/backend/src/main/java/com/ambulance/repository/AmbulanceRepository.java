package com.ambulance.repository;

import com.ambulance.model.Ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AmbulanceRepository extends JpaRepository<Ambulance, Long> {
    List<Ambulance> findByStatus(Ambulance.Status status);
    Optional<Ambulance> findByDriverId(Long driverId);
}
