package com.healthcare.services;

import com.healthcare.dto.insuranceDto.InsuranceRequest;
import com.healthcare.dto.patientDto.PatientRequest;
import com.healthcare.dto.patientDto.PatientResponse;
import com.healthcare.models.InsuranceEntity;
import com.healthcare.models.PatientEntity;
import com.healthcare.repository.InsuranceEntityRepository;
import com.healthcare.repository.PatientEntityRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientEntityService {
    private final PatientEntityRepository patientEntityRepository;
//    public PatientResponse addPatient(PatientRequest entity){
//        PatientEntity patient=convertToPatient(entity);
//        patientEntityRepository.save(patient);
//        return covertToResponse(patient);
//    }
    public PatientEntity addPatientInsurance(PatientEntity patient, InsuranceEntity insurance){
        insurance.setPatientEntity(patient);
        patient.setInsurance(insurance);
        return patientEntityRepository.save(patient);
    }
    public List<PatientEntity> getAllPatient(){
        return patientEntityRepository.findAllWithDetails();
    }
    @Cacheable(value = "patient",key = "#email")
    public PatientResponse getSinglePatient(String email){
        PatientEntity patient=patientEntityRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found"));
        return new PatientResponse(patient.getPatientName(),patient.getEmail(),patient.getRoomNumber(),patient.getPatientGender());
    }
}
