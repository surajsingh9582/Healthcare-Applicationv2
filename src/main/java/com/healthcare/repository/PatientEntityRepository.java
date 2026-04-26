package com.healthcare.repository;

import com.healthcare.models.PatientEntity;
import com.healthcare.services.PatientEntityService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PatientEntityRepository extends JpaRepository<PatientEntity, Integer> {
    Optional<PatientEntity> findByEmail(String patientEmail);
    @Query("SELECT DISTINCT p FROM PatientEntity p LEFT JOIN FETCH p.insurance LEFT JOIN FETCH p.appointment")
    List<PatientEntity> findAllWithDetails();
}