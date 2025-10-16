package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.AlertRequest;
import com.ra.base_spring_boot.services.NurseAlertService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nurse/alerts")
public class NurseAlertController {
    @Autowired
    private NurseAlertService nurseAlertService;

    @PostMapping
    public ResponseEntity<?> createAlert(@Valid @RequestBody AlertRequest alertRequest) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(nurseAlertService.createAlert(alertRequest))
                        .build()
        );
    }

    @GetMapping("/{departmentId}/{patientId}")
    public ResponseEntity<?> getAlert(@PathVariable Long departmentId, @PathVariable Long patientId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(nurseAlertService.getAlertListInDepartment(page, size, departmentId, patientId))
                        .build()
        );
    }
}
