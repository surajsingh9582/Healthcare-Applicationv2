package com.healthcare.services;

import com.healthcare.dto.insuranceDto.InsuranceRequest;
import com.healthcare.dto.insuranceDto.InsuranceResponse;
import com.healthcare.models.InsuranceEntity;
import com.healthcare.repository.InsuranceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceEntityService {
    private final InsuranceEntityRepository repository;
    public InsuranceResponse addInsurance(InsuranceRequest request){
        InsuranceEntity entity=convertToRequest(request);
        repository.save(entity);
        return convertToResponse(entity);
    }

    private InsuranceResponse convertToResponse(InsuranceEntity entity) {
        return InsuranceResponse.builder()
                .insuranceCreatedAt(entity.getCreatedAt())
                .insuranceValidUpTo(entity.getValidUpTo())
                .insurancePolicyProvider(entity.getPolicyProvider())
                .insurancePolicyNumber(entity.getPolicyNumber())
                .build();
    }

    private InsuranceEntity convertToRequest(InsuranceRequest request) {
        return InsuranceEntity.builder()
                .createdAt(request.getInsuranceCreatedAt())
                .policyNumber(request.getInsurancePolicyNumber())
                .validUpTo(request.getInsuranceValidUpTo())
                .policyProvider(request.getInsurancePolicyProvider())
                .build();
    }
}
