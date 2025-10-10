package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.LabTestRequest;
import com.ra.base_spring_boot.model.LabTest;
import com.ra.base_spring_boot.services.LabTestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/doctor/lab-tests")
@RequiredArgsConstructor
public class DoctorLabTestController {
    private final LabTestService labTestService;

    @PostMapping
    public ResponseEntity<?> handleCreateLabTest(@Valid @RequestBody LabTestRequest labTestRequest)
    {
        LabTest labTest = labTestService.addLabTest(labTestRequest);
        return ResponseEntity.created(URI.create("/api/doctor/lab-tests/" + labTest.getId())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(labTest)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllLabTests(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(labTestService.getAllLabTests(page, size))
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> handleGetLabTestById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(labTestService.findById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> handleUpdateLabTest(
            @Valid @RequestBody LabTestRequest labTestRequest,
            @PathVariable Long id)
    {
        labTestService.updateLabTest(id, labTestRequest);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated labTest successfully")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> handleDeleteLabTest(@PathVariable Long id)
    {
        labTestService.deleteLabTest(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted labTest successfully")
                        .build()
        );
    }
}
