package com.healthcare.dto.appointmentDto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequest {
    private LocalDateTime appointmentTime;
    private String appointmentReason;
}
