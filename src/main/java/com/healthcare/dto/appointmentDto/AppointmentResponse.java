package com.healthcare.dto.appointmentDto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentResponse {
    private LocalDateTime appointmentTime;
    private String appointmentReason;
}
