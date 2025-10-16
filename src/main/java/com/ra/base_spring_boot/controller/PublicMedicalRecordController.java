package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.MedicalRecordAccessUpdate;
import com.ra.base_spring_boot.services.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/medical-records")
public class PublicMedicalRecordController {
    @Autowired
    private MedicalRecordService medicalRecordService;

    @GetMapping
    public ResponseEntity<?> listMedicalRecords(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int pageSize) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.listMedicalRecords(page, pageSize))
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMedicalRecordById(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.getById(id))
                        .build()
        );
    }

    @PatchMapping("/{id}/access")
    public ResponseEntity<?> updateMedicalRecord(@PathVariable Long id,@Valid @RequestBody MedicalRecordAccessUpdate request) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.updateMedicalRecord(id, request))
                        .build()
        );
    }
}
