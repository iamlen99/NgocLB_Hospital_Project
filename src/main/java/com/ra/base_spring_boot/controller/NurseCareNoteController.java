package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.CareNoteRequest;
import com.ra.base_spring_boot.dto.req.VitalSignRequest;
import com.ra.base_spring_boot.services.NurseCareNoteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/nurse/care-notes")
public class NurseCareNoteController {
    @Autowired
    private NurseCareNoteService nurseCareNoteService;

    @PostMapping
    public ResponseEntity<?> createCareNote(@Valid @RequestBody CareNoteRequest careNoteRequest, @RequestParam(required = false) List<VitalSignRequest> vitalSignRequests) {
        return ResponseEntity.created(URI.create("/api/nurse/care-notes")).body(
                ResponseWrapper.builder()
                        .data(nurseCareNoteService.createCareNote(careNoteRequest, vitalSignRequests))
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .build()
        );
    }

    @GetMapping("/{departmentId}/{patientId}")
    public ResponseEntity<?> getListCareNotesByPatientId(@PathVariable Long departmentId, @PathVariable Long patientId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "0") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(nurseCareNoteService.findAllCareNoteInDepartment(page, size, departmentId, patientId))
                        .build()
        );
    }

    @PatchMapping("vital/{careNoteId}")
    public ResponseEntity<?> deleteVitalCareNote(@PathVariable Long careNoteId, @RequestParam List<Long> vitalSignIds) {
        nurseCareNoteService.deleteVitalCareNote(careNoteId, vitalSignIds);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("The vitals care note has been deleted")
                        .build()
        );
    }

    @PatchMapping("/{careNoteId}")
    public ResponseEntity<?> addVitalCareNote(@PathVariable Long careNoteId, @RequestParam List<VitalSignRequest> vitalSignIds) {
        nurseCareNoteService.addVitalCareNote(careNoteId, vitalSignIds);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data("The vitals care note has been added")
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }
}
