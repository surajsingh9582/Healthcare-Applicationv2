package com.healthcare.services;

import com.healthcare.config.UserNotFoundException;
import com.healthcare.models.AppointmentEntity;
import com.healthcare.models.DoctorEntity;
import com.healthcare.models.PatientEntity;
import com.healthcare.repository.AppointmentEntityRepository;
import com.healthcare.repository.DoctorEntityRepository;
import com.healthcare.repository.PatientEntityRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentEntityService {
    private final AppointmentEntityRepository repository;
    private final PatientEntityRepository patientEntityRepository;
    private final DoctorEntityRepository doctorEntityRepository;

    public AppointmentEntity addAppointment(AppointmentEntity appointment,String patientEmail,String doctorEmail){
        PatientEntity patient=patientEntityRepository.findByEmail(patientEmail).orElseThrow(()->new UserNotFoundException("patient not found"));
        DoctorEntity doctor=doctorEntityRepository.findByEmail(doctorEmail).orElseThrow(()->new UserNotFoundException("Doctor not found"));
        doctor.getAppointment().add(appointment);
        patient.getAppointment().add(appointment);
        appointment.setDoctor(doctor);
        appointment.setPatientEntity(patient);
        return repository.save(appointment);
    }
    public List<AppointmentEntity> getAllData(){
        return repository.findAll();
    }
//    public AppointmentResponse addAppointment(AppointmentRequest request){
//        AppointmentEntity appointment=convertToRequest(request);
//        repository.save(appointment);
//        return convertToResponse(appointment);
//    }
//
//    private AppointmentResponse convertToResponse(AppointmentEntity appointment) {
//        return AppointmentResponse.builder()
//                .appointmentReason(appointment.getAppointmentReason())
//                .appointmentTime(appointment.getAppointmentTime())
//                .build();
//    }
//
//    private AppointmentEntity convertToRequest(AppointmentRequest request) {
//        return AppointmentEntity.builder()
//                .appointmentReason(request.getAppointmentReason())
//                .appointmentTime(request.getAppointmentTime())
//                .build();
//    }
}
