package com.healthcare.dto.insuranceDto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsuranceResponse {
    private String insurancePolicyNumber;
    private String insurancePolicyProvider;
    private LocalDate insuranceCreatedAt;
    private LocalDate insuranceValidUpTo;
}
