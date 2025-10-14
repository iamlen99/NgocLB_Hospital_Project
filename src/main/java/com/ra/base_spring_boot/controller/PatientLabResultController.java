package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import com.ra.base_spring_boot.services.LabResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patient/lab-results")
@RequiredArgsConstructor
public class PatientLabResultController {
    private final LabResultService labResultService;

    @GetMapping
    public ResponseEntity<?> handleFindByCurrentPatient()
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(labResultService.getLabResultsByCurrentPatient())
                        .build()
        );
    }
}

