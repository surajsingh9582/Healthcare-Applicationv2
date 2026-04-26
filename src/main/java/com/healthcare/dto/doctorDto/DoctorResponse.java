package com.healthcare.dto.doctorDto;

import lombok.*;

@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponse {
    private String doctorName;
    private String doctorEmail;
    private String doctorSpecialist;
    private String doctorDepartment;
}
