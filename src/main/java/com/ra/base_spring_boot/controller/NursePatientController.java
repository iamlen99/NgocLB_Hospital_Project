package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.NurseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nurse/patients")
public class NursePatientController {
    @Autowired
    private NurseService nurseService;

    @GetMapping("/{departmentId}")
    public ResponseEntity<?> getPatientListInDepartment(@PathVariable Long departmentId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(nurseService.findAllPatientInDepartment(page, size, departmentId))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @GetMapping("/{departmentId}/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable Long id, @PathVariable Long departmentId) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(nurseService.findPatientById(id, departmentId))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }
}
