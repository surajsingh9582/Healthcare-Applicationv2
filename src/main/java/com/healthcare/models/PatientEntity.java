package com.healthcare.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "patient")
public class PatientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patientId")
    private Integer id;
    @Column(name = "patientName")
    private String patientName;
    @Column(name = "PatientGender")
    private String patientGender;
    @Column(name = "patientEmail",nullable = false,unique = true)
    private String email;
    @Column(name = "patientRoomNumber")
    private String roomNumber;
    @Column(name = "patientBloodGroup")
    private String bloodGroup;
    @CreationTimestamp
    @Column(name = "patientCreationDate")
    private LocalDate date;
    @OneToOne(mappedBy = "patientEntity",cascade = CascadeType.ALL)
    @JsonIgnore
    private InsuranceEntity insurance;
    @OneToMany(mappedBy = "patientEntity")
    private List<AppointmentEntity> appointment=new ArrayList<>();
}
