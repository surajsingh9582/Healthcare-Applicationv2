package com.healthcare.repository;

import com.healthcare.models.DoctorEntity;
import com.healthcare.models.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorEntityRepository extends JpaRepository<DoctorEntity, Integer> {
    Optional<DoctorEntity> findByEmail(String patientEmail);
}