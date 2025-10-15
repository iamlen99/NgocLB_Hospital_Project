package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.MedicationOrderRequestStatus;
import com.ra.base_spring_boot.services.NurseMedicationOrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/nurse/medication-orders")
public class NurseMedicationOrderController {
    @Autowired
    private NurseMedicationOrderService nurseMedicationOrderService;

    @GetMapping("/{departmentId}")
    public ResponseEntity<?> findAllMedicationOrderInDepartment(@PathVariable Long departmentId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(nurseMedicationOrderService.findAllMedicationOrderInDepartment(page, size, departmentId))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,@Valid @RequestBody MedicationOrderRequestStatus medicationOrderRequestStatus) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(nurseMedicationOrderService.updateStatus(medicationOrderRequestStatus, id))
                        .build()
        );
    }
}
