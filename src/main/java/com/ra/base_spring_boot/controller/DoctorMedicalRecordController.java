package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.ConsultRequest;
import com.ra.base_spring_boot.dto.req.MedicalRecordRequest;
import com.ra.base_spring_boot.dto.req.ReferralRequest;
import com.ra.base_spring_boot.dto.req.VisitEncounterRequest;
import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.VisitEncounter;
import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/doctor/medical-records")
@RequiredArgsConstructor
public class DoctorMedicalRecordController {
    private final IMedicalRecordService medicalRecordService;

    @GetMapping
    public ResponseEntity<?> handleGetAllMedicalRecords(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.findAllByCurrentDoctor(page, size))
                        .build()
        );
    }

    @GetMapping("/{medicalRecordId}")
    public ResponseEntity<?> handleGetMedicalRecordById(
            @PathVariable Long medicalRecordId) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.findByIdAndCurrentDoctorId(medicalRecordId))
                        .build()
        );
    }

    @PatchMapping("/{medicalRecordId}/encounters")
    public ResponseEntity<?> handleAddVisitEncounter(
            @RequestBody VisitEncounterRequest request,
            @PathVariable Long medicalRecordId) {
        VisitEncounter encounter = medicalRecordService.addVisitEncounter(medicalRecordId, request);
        return ResponseEntity.created(URI.create("/api/doctor/encounters/" + encounter.getId())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(201)
                        .data(encounter)
                        .build()
        );
    }

    @PatchMapping("/{medicalRecordId}/status")
    public ResponseEntity<?> handleAddVisitEncounter(
            @RequestParam MedicalRecordStatus status,
            @PathVariable Long medicalRecordId) {
        medicalRecordService.changeStatus(medicalRecordId, status);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Changed status successfully")
                        .build()
        );
    }

    @PostMapping("/{medicalRecordId}/referral")
    public ResponseEntity<?> handleReferralPatient(
            @RequestParam ReferralRequest request,
            @PathVariable Long medicalRecordId) {
        medicalRecordService.referralPatient(medicalRecordId, request);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Referral patient successfully")
                        .build()
        );
    }

    @PostMapping("/{medicalRecordId}/consult")
    public ResponseEntity<?> handleConsultDoctor(
            @RequestParam ConsultRequest request,
            @PathVariable Long medicalRecordId) {
        medicalRecordService.consultDoctor(medicalRecordId, request);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Consult Doctor successfully")
                        .build()
        );
    }
}
