package com.healthcare.controllers;

import com.healthcare.dto.departmentDto.DepartmentRequest;
import com.healthcare.dto.departmentDto.DepartmentResponse;
import com.healthcare.services.DepartmentEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/department")
public class DepartmentEntityController {
    private final DepartmentEntityService service;
    @PostMapping
    public ResponseEntity<DepartmentResponse> addDepartment(@RequestBody DepartmentRequest request){
        return ResponseEntity.ok().body(service.addDepartment(request));
    }
}
