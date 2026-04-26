package com.healthcare.dto.insuranceDto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InsuranceRequest {
    private String insurancePolicyNumber;
    private String insurancePolicyProvider;
    private LocalDate insuranceCreatedAt;
    private LocalDate insuranceValidUpTo;
}
