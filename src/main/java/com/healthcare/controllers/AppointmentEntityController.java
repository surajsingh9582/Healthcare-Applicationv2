package com.healthcare.controllers;

import com.healthcare.dto.appointmentDto.AppointmentRequest;
import com.healthcare.dto.appointmentDto.AppointmentResponse;
import com.healthcare.models.AppointmentEntity;
import com.healthcare.services.AppointmentEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointment")
public class AppointmentEntityController {
    private final AppointmentEntityService service;

    @PostMapping
    public AppointmentEntity addAppointment(@RequestBody AppointmentEntity appointment,@RequestParam("patient") String patientEmail,@RequestParam("doctor") String doctorEmail){
        return service.addAppointment(appointment,patientEmail,doctorEmail);
    }
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<AppointmentEntity>> getAppointment(){
        return ResponseEntity.ok().body(service.getAllData());
    }

//    @PostMapping
//    public AppointmentResponse addPatient(@RequestBody AppointmentRequest request){
//        return service.addAppointment(request);
//    }
}
