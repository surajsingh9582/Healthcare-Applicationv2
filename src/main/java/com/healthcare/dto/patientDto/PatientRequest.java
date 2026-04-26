package com.healthcare.dto.patientDto;

import com.healthcare.models.InsuranceEntity;
import lombok.*;

@Getter@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequest {
    private String patientName;
    private String patientGender;
    private String patientEmail;
    private String patientRoomNumber;
    private String patientBloodGroup;
}
