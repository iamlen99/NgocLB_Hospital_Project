package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.LabResultDTO;
import com.ra.base_spring_boot.model.LabResult;
import com.ra.base_spring_boot.services.LabResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/doctor/lab-results")
@RequiredArgsConstructor
public class DoctorLabResultController {
    private final LabResultService labResultService;

    @PostMapping
    public ResponseEntity<?> handleCreateLabResult(@Valid @RequestBody LabResultDTO request)
    {
        LabResult labResult = labResultService.addLabResult(request);
        return ResponseEntity.created(URI.create("/api/doctor/lab-results/" + labResult.getId())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(labResult)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllLabResults(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(labResultService.getAllLabResults(page, size))
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> handleGetLabResultById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(labResultService.findById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> handleUpdateLabResult(
            @Valid @RequestBody LabResultDTO request,
            @PathVariable Long id)
    {
        labResultService.updateLabResult(id, request);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated labResult successfully")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> handleDeleteLabResult(@PathVariable Long id)
    {
        labResultService.deleteLabResult(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted labResult successfully")
                        .build()
        );
    }

    @PatchMapping("/{id}/verify")
    public ResponseEntity<?> handleVerifyLabResult(@PathVariable Long id)
    {
        labResultService.verifyLabResult(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Verify labResult successfully")
                        .build()
        );
    }
}
