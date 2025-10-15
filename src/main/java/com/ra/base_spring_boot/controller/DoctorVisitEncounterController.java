package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.VisitEncounterRequest;
import com.ra.base_spring_boot.services.VisitEncounterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/doctor/encounters")
public class DoctorVisitEncounterController {
    @Autowired
    private VisitEncounterService visitEncounterService;

    @PostMapping
    public ResponseEntity<?> createVisitEncounter(@Valid @RequestBody VisitEncounterRequest visitEncounterRequest) {
        return ResponseEntity.created(URI.create("/api/doctor/encounters")).body(
                ResponseWrapper.builder()
                        .data(visitEncounterService.createVisitEncounter(visitEncounterRequest))
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateVisitEncounter(@Valid @RequestBody VisitEncounterRequest visitEncounterRequest, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(visitEncounterService.updateVisitEncounter(visitEncounterRequest))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }
}
