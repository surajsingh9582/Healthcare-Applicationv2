package com.healthcare.controllers;

import com.healthcare.dto.insuranceDto.InsuranceRequest;
import com.healthcare.dto.insuranceDto.InsuranceResponse;
import com.healthcare.services.InsuranceEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/insurance")
public class InsuranceEntityController {
    private final InsuranceEntityService service;
    @PostMapping
    public ResponseEntity<InsuranceResponse> addInsurance(@RequestBody InsuranceRequest request){
        return ResponseEntity.ok().body(service.addInsurance(request));
    }
}
