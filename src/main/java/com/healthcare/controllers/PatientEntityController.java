package com.healthcare.controllers;

import com.healthcare.dto.patientDto.PatientInsuranceDto;
import com.healthcare.dto.patientDto.PatientRequest;
import com.healthcare.dto.patientDto.PatientResponse;
import com.healthcare.models.InsuranceEntity;
import com.healthcare.models.PatientEntity;
import com.healthcare.services.PatientEntityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor

public class PatientEntityController {
    private final PatientEntityService patientEntityService;
//    @PostMapping
//    public ResponseEntity<PatientResponse> addPatients(@RequestBody PatientRequest patientEntity){
//        return ResponseEntity.ok().body(patientEntityService.addPatient(patientEntity));
//    }
    @PostMapping("/insert")
    public PatientEntity addPatient(@Valid @RequestBody PatientInsuranceDto patientInsuranceDto){
        PatientEntity patientRequest=convertToPatient(patientInsuranceDto);
        InsuranceEntity insurance=convertToInsurance(patientInsuranceDto);
        return patientEntityService.addPatientInsurance(patientRequest,insurance);
    }
    @GetMapping("patient")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<PatientEntity>> getAllData(){
        return ResponseEntity.ok().body(patientEntityService.getAllPatient());
    }
    private InsuranceEntity convertToInsurance(PatientInsuranceDto patientInsuranceDto) {
        return InsuranceEntity.builder()
                .createdAt(patientInsuranceDto.getInsurance().getCreatedAt())
                .policyProvider(patientInsuranceDto.getInsurance().getPolicyProvider())
                .validUpTo(patientInsuranceDto.getInsurance().getValidUpTo())
                .policyNumber(patientInsuranceDto.getInsurance().getPolicyNumber())
                .build();
    }

    private PatientEntity convertToPatient(PatientInsuranceDto patientInsuranceDto) {
        return PatientEntity.builder()
                .patientGender(patientInsuranceDto.getPatientGender())
                .patientName(patientInsuranceDto.getPatientName())
                .email(patientInsuranceDto.getPatientEmail())
                .bloodGroup(patientInsuranceDto.getPatientBloodGroup())
                .roomNumber(patientInsuranceDto.getPatientRoomNumber())
                .build();
    }

    @PostMapping("/patients")
    public ResponseEntity<String> addPatients(@Valid @RequestBody List<PatientInsuranceDto> patientInsuranceDto){
        try{
            for(PatientInsuranceDto insuranceDto:patientInsuranceDto){
                PatientEntity patient=convertToPatient(insuranceDto);
                InsuranceEntity insurance=convertToInsurance(insuranceDto);
                patientEntityService.addPatientInsurance(patient,insurance);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return ResponseEntity.ok().body("Successfully added");
    }
    @GetMapping("/data")
    public ResponseEntity<PatientResponse> getSingle(@RequestParam String email){
        return ResponseEntity.ok(patientEntityService.getSinglePatient(email));
    }
//    private PatientEntity convertToPatient(PatientRequest entity) {
//        return PatientEntity.builder()
//                .patientGender(entity.getPatientGender())
//                .patientName(entity.getPatientName())
//                .bloodGroup(entity.getPatientBloodGroup())
//                .roomNumber(entity.getPatientRoomNumber())
//                .email(entity.getPatientEmail())
//                .build();
//    }
//
//    private PatientResponse covertToResponse(PatientEntity entity) {
//        return PatientResponse.builder()
//                .patientEmail(entity.getEmail())
//                .patientGender(entity.getPatientGender())
//                .patientName(entity.getPatientName())
//                .patientRoomNumber(entity.getRoomNumber())
//                .build();
//    }
}
