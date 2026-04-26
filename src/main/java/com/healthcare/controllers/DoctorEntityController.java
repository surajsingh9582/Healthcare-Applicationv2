package com.healthcare.controllers;

import com.healthcare.dto.doctorDto.DoctorRequest;
import com.healthcare.dto.doctorDto.DoctorResponse;
import com.healthcare.services.DoctorEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorEntityController {
    private final DoctorEntityService service;
    @PostMapping
    public ResponseEntity<DoctorResponse> addDoctor(@RequestBody DoctorRequest request,@RequestParam(name = "department") String departmentDoctor){
        return ResponseEntity.ok().body(service.addDoctor(request,departmentDoctor));
    }
}
