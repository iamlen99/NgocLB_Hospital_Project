package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor/patients")
@RequiredArgsConstructor
public class DoctorPatientController {
    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<?> handleGetAllPatientsByDepartment(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientService.findAllByCurrentDoctor(page, size))
                        .build()
        );
    }

    @GetMapping("/{appointmentId}")
    public ResponseEntity<?> handleGetPatientById(
            @PathVariable Long appointmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientService.findByIdAndCurrentDoctor(appointmentId))
                        .build()
        );
    }
}
