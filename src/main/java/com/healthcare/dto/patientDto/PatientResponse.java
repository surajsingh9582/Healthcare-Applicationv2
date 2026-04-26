package com.healthcare.dto.patientDto;

import lombok.*;


@Data
@Builder
@AllArgsConstructor
public class PatientResponse {
    private String patientName;
    private String patientEmail;
    private String patientRoomNumber;
    private String patientGender;
}
