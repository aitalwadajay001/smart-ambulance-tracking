package com.ambulance.repository;

import com.ambulance.model.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmergencyRequestRepository extends JpaRepository<EmergencyRequest, Long> {
    List<EmergencyRequest> findByPatientIdOrderByCreatedAtDesc(Long patientId);
    List<EmergencyRequest> findByStatus(EmergencyRequest.Status status);
    List<EmergencyRequest> findByAmbulanceIdOrderByCreatedAtDesc(Long ambulanceId);
    List<EmergencyRequest> findByAmbulanceDriverIdOrderByCreatedAtDesc(Long driverId);
    List<EmergencyRequest> findByHospitalIdOrderByCreatedAtDesc(Long hospitalId);
    List<EmergencyRequest> findAllByOrderByCreatedAtDesc();
}
