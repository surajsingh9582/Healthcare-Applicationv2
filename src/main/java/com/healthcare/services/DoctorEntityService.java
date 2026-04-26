package com.healthcare.services;

import com.healthcare.config.UserNotFoundException;
import com.healthcare.dto.doctorDto.DoctorRequest;
import com.healthcare.dto.doctorDto.DoctorResponse;
import com.healthcare.models.DepartmentEntity;
import com.healthcare.models.DoctorEntity;
import com.healthcare.repository.DepartmentEntityRepository;
import com.healthcare.repository.DoctorEntityRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorEntityService {
    private final DoctorEntityRepository repository;
    private final DepartmentEntityRepository departmentEntityRepository;
    public DoctorResponse addDoctor(DoctorRequest request,String department){
        DepartmentEntity department1=departmentEntityRepository.findByName(department).orElseThrow(()-> new UserNotFoundException("Department is not available"));
        DoctorEntity doctor=convertToRequest(request);
        doctor.setDepartment(department1);
        repository.save(doctor);
        return convertToResponse(doctor);
    }
//    public DoctorResponse addDoctor(DoctorRequest request){
//        DoctorEntity doctor=convertToRequest(request);
//        repository.save(doctor);
//        return convertToResponse(doctor);
//    }
//
    private DoctorResponse convertToResponse(DoctorEntity doctor) {
        return DoctorResponse.builder()
                .doctorSpecialist(doctor.getSpecialist())
                .doctorEmail(doctor.getEmail())
                .doctorName(doctor.getName())
                .doctorDepartment(doctor.getDepartment().getName())
                .build();
    }
//
    private DoctorEntity convertToRequest(DoctorRequest request) {
        return DoctorEntity.builder()
                .name(request.getDoctorName())
                .email(request.getDoctorEmail())
                .gender(request.getDoctorGender())
                .specialist(request.getDoctorSpecialist())
                .build();
    }
}
