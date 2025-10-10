package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.NurseLabRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("//api/nurse/lab-requests")
public class NurseLabRequestController {
    @Autowired
    private NurseLabRequestService nurseLabRequestService;

    @GetMapping("/{departmentId}/{labTestId}")
    public ResponseEntity<?> getLabRequestById(@PathVariable Long departmentId, @PathVariable Long labTestId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(nurseLabRequestService.findAllLabRequestInDepartment(page, size, labTestId, departmentId))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PatchMapping("/{id}/collect/{departmentId}")
    public ResponseEntity<?> updateLabRequestCollected(@PathVariable Long departmentId, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(nurseLabRequestService.updateLabRequestCollected(departmentId, id))
                        .build()
        );
    }

    @PatchMapping("/{id}/transfer/{departmentId}")
    public ResponseEntity<?> updateLabRequestTransfer(@PathVariable Long departmentId, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(nurseLabRequestService.updateLabRequestTransfer(departmentId, id))
                        .build()
        );
    }
}
