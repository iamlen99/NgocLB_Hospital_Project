package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.InsuranceNumberRequest;
import com.ra.base_spring_boot.dto.req.PatientProfileRequest;
import com.ra.base_spring_boot.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient/profile")
@RequiredArgsConstructor
public class PatientProfileController {
    private final PatientService patientService;

    @GetMapping("/{id}")
    public ResponseEntity<?> handleFindPatientById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientService.findByPatientId(id))
                        .build()
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> handleUpdatePatientProfile(@PathVariable Long id, @RequestBody PatientProfileRequest request)
    {
        patientService.updatePatient(id, request);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated patient profile successfully!")
                        .build()
        );
    }

    @PatchMapping("/insurance/{id}")
    public ResponseEntity<?> handleUpdateInsuranceNumber(@PathVariable Long id, @RequestBody InsuranceNumberRequest request)
    {
        patientService.updatePatientInsuranceNumber(id, request);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated insurance number successfully!")
                        .build()
        );
    }
}

