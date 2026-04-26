package com.healthcare.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "appointment")
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appointmentId")
    private Integer id;
    @Column(name = "appointmentTime",nullable = false)
    private LocalDateTime appointmentTime;
    @Column(name = "appointmentReason",nullable = false)
    private String appointmentReason;
    @ManyToOne
    @JoinColumn(name = "patientId")
    @JsonIgnore
    private PatientEntity patientEntity;
    @ManyToOne
    @JoinColumn(name = "doctorId")
    @JsonIgnore
    private DoctorEntity doctor;
}
