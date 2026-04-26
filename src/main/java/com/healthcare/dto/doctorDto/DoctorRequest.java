package com.healthcare.dto.doctorDto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorRequest {
    private String doctorName;
    private String doctorEmail;
    private String doctorGender;
    private String doctorSpecialist;
}
