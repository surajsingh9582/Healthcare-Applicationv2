package com.healthcare.services;

import com.healthcare.dto.departmentDto.DepartmentRequest;
import com.healthcare.dto.departmentDto.DepartmentResponse;
import com.healthcare.models.DepartmentEntity;
import com.healthcare.repository.DepartmentEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentEntityService {
    private final DepartmentEntityRepository repository;
    public DepartmentResponse addDepartment(DepartmentRequest request){
        DepartmentEntity department=convertToRequest(request);
        repository.save(department);
        return convertToResponse(department);
    }

    private DepartmentResponse convertToResponse(DepartmentEntity department) {
        return DepartmentResponse.builder()
                .departmentName(department.getName())
                .build();
    }

    private DepartmentEntity convertToRequest(DepartmentRequest request) {
        return DepartmentEntity.builder()
                .name(request.getDepartmentName())
                .build();
    }
}
