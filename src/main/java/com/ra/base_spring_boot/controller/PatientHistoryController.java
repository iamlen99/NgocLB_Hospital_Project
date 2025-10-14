package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.PatientHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patient/history")
@RequiredArgsConstructor
public class PatientHistoryController {
    private final PatientHistoryService patientHistoryService;

    @GetMapping
    public ResponseEntity<?> handleFindCurrentPatientHistory()
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientHistoryService.findByCurrentPatient())
                        .build()
        );
    }
}

