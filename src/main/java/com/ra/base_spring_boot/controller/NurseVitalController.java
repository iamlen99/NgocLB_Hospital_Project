package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.VitalSignRequest;
import com.ra.base_spring_boot.services.NurseVitalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/nurse/vitals")
public class NurseVitalController {
    @Autowired
    private NurseVitalService nurseVitalService;

    @PostMapping
    public ResponseEntity<?> createVitals(@Valid @RequestBody VitalSignRequest vitalSignRequest, @RequestParam Long careNoteId) {
        return ResponseEntity.created(URI.create("/api/nurse/vitals")).body(
                ResponseWrapper.builder()
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .data(nurseVitalService.createVitalSign(vitalSignRequest, careNoteId))
                        .build()
        );
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<?> getVitals(@PathVariable Long patientId, @RequestParam Long departmentId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(nurseVitalService.findAllVitalSignInDepartment(page, size, departmentId, patientId))
                        .status(HttpStatus.OK)
                        .code(200)
                        .build()
        );
    }
}
