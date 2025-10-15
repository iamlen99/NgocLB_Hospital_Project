package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.services.PatientAppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class PatientAppointmentController {
    @Autowired
    private PatientAppointmentService patientAppointmentService;

    @GetMapping("/doctors")
    public ResponseEntity<?> getDoctorList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .data(patientAppointmentService.getDoctorList(page, size))
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @GetMapping("/doctors/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(patientAppointmentService.getDoctorByDoctorId(id))
                        .build()
        );
    }

    @PostMapping("/appointments")
    public ResponseEntity<?> createAppointment(@Valid @RequestBody AppointmentRequest appointmentRequest) {
        return ResponseEntity.created(URI.create("/api/appointments")).body(
                ResponseWrapper.builder()
                        .data(patientAppointmentService.createAppointment(appointmentRequest))
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .build()
        );
    }

    @GetMapping("/appointments/mine")
    public ResponseEntity<?> getAppointmentsByMine(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .data(patientAppointmentService.getMineAppointmentList(page, size))
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PatchMapping("/appointments/{id}/cancel")
    public ResponseEntity<?> cancelAppointment(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .data(patientAppointmentService.cancelAppointment(id))
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PatchMapping("/appointments/{id}/reschedule")
    public ResponseEntity<?> rescheduleAppointment(@PathVariable Long id, @RequestParam LocalDateTime newAppointmentDate) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(patientAppointmentService.rescheduleAppointment(id, newAppointmentDate))
                        .build()
        );
    }
}
