package com.healthcare.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "doctor")
public class DoctorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctorId")
    private int id;
    @Column(name = "doctorName")
    private String name;
    @Column(name = "doctorGender")
    private String gender;
    @Column(name = "doctorSpecialist")
    private String specialist;
    @Column(name = "doctorEmail",nullable = false,unique = true)
    private String email;
    @OneToMany(mappedBy = "doctor")
    private List<AppointmentEntity> appointment=new ArrayList<>();
    @ManyToMany
    @JoinTable(
            name = "doctor_department",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "department_id")
    )
    private Set<DepartmentEntity> departmentEntitySet=new HashSet<>();
    @OneToOne
    @JoinColumn(name = "departmentId")
    private DepartmentEntity department;
}
