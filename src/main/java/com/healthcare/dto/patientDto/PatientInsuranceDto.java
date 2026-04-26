package com.healthcare.dto.patientDto;

import com.healthcare.models.InsuranceEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientInsuranceDto {
    @NotNull(message = "Name should be there")
    private String patientName;
    @NotNull(message = "Name should be there")
    private String patientGender;
    @Email(message = "Valid email address")
    @NotNull(message = "Email should be there")
    private String patientEmail;
    @NotNull(message = "room number should be there")
    private String patientRoomNumber;
    @NotNull(message = "blood group should be there")
    private String patientBloodGroup;
    private InsuranceEntity insurance;
}
