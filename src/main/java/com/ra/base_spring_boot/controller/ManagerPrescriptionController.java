package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.PrescriptionDetailRequest;
import com.ra.base_spring_boot.dto.req.PrescriptionRequest;
import com.ra.base_spring_boot.services.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/doctor/prescriptions")
public class ManagerPrescriptionController {
    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping
    public ResponseEntity<?> addPrescription(@Valid @RequestBody PrescriptionRequest prescriptionRequest, @RequestParam(required = false) List<PrescriptionDetailRequest> prescriptionDetailRequests) {
        return ResponseEntity.created(URI.create("/api/doctor/prescriptions")).body(
                ResponseWrapper.builder()
                        .data(prescriptionService.createPrescription(prescriptionRequest, prescriptionDetailRequests))
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDetailPrescription(@PathVariable Long id, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(prescriptionService.findByPrescriptionId(id, page, size))
                        .status(HttpStatus.OK)
                        .code(200)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePrescription(@PathVariable Long id, @RequestBody PrescriptionRequest prescriptionRequest, @RequestParam(required = false) List<PrescriptionDetailRequest> prescriptionDetailRequests) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(prescriptionService.updatePrescription(id, prescriptionRequest, prescriptionDetailRequests))
                        .build()
        );
    }

    @PutMapping("details/{id}")
    public ResponseEntity<?> addListDetail(@PathVariable Long id, @RequestParam List<PrescriptionDetailRequest> prescriptionDetailRequests) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(prescriptionService.createPrescriptionList(id, prescriptionDetailRequests))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePrescription(@PathVariable Long id) {
        prescriptionService.deleteById(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Prescription has been deleted")
                        .build()
        );
    }

    @PostMapping("/{id}/details")
    public ResponseEntity<?> addDetail(@PathVariable Long id,@Valid @RequestBody PrescriptionDetailRequest prescriptionDetailRequest) {
        return ResponseEntity.created(URI.create("/api/doctor/prescriptions/{id}/details")).body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(prescriptionService.createPrescriptionDetail(prescriptionDetailRequest, id))
                        .build()
        );
    }

    @DeleteMapping("/{id}/details/{drugId}")
    public ResponseEntity<?> deleteDetail(@PathVariable Long id, @PathVariable Long drugId) {
        prescriptionService.deleteDetailByDrug(id, drugId);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Prescription has been deleted")
                        .build()
        );
    }

}
