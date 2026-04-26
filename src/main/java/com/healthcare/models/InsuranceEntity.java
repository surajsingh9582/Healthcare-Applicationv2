package com.healthcare.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "insurance")
public class InsuranceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "insuranceId")
    private Integer id;
    @Column(name = "insurancePolicyNumber",nullable = false,unique = true)
    private String policyNumber;
    @Column(name = "insurancePolicyProvider",nullable = false)
    private String policyProvider;
    @Column(name = "insuranceCreatedAt")
    private LocalDate createdAt;
    @Column(name = "insuranceValidUpTo")
    private LocalDate validUpTo;
    @OneToOne
    @JoinColumn(name = "patientId",nullable = false)
    private PatientEntity patientEntity;

}
