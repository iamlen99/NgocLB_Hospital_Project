package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient/medical-records")
@RequiredArgsConstructor
public class PatientMedicalRecordController {
    private final IMedicalRecordService medicalRecordService;

    @GetMapping
    public ResponseEntity<?> handleFindByCurrentPatient(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.findAllByCurrentPatient(page, size))
                        .build()
        );
    }
}

