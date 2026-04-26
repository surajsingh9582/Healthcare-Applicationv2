package com.healthcare.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "department")
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "departmentId")
    private int id;
    @Column(name = "departmentName",nullable = false)
    private String name;
    @ManyToMany(mappedBy = "departmentEntitySet")
    private Set<DoctorEntity> doctor=new HashSet<>();
    @OneToOne(mappedBy = "department")
    private DoctorEntity doctorEntity;
}
