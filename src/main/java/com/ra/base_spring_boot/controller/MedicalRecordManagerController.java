package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager/medical-records")
@RequiredArgsConstructor
public class MedicalRecordManagerController {
    private final IMedicalRecordService medicalRecordService;

    @GetMapping("/departments/{departmentId}")
    public ResponseEntity<?> handleGetAllMedicalReportsByDepartment(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @PathVariable Long departmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.findAllByDepartmentId(departmentId, page, size))
                        .build()
        );
    }

    @GetMapping("/{medicalRecordId}/departments/{departmentId}")
    public ResponseEntity<?> handleGetMedicalReportById(
            @PathVariable Long medicalRecordId,
            @PathVariable Long departmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(medicalRecordService.findByIdAndDepartmentId(medicalRecordId, departmentId))
                        .build()
        );
    }

//    @PutMapping("/{medicalRecordId}/departments/{departmentId}")
//    public ResponseEntity<?> handleUpdateMedicalReport(
//            @Valid @RequestBody MedicalReportRequest medicalRecordRequest,
//            @PathVariable Long departmentId,
//            @PathVariable Long medicalRecordId)
//    {
//        medicalRecordService.updateMedicalReport(medicalRecordId,departmentId, medicalRecordRequest);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Updated medicalRecord successfully")
//                        .build()
//        );
//    }
//
//    @DeleteMapping("/medicalRecords/{medicalRecordId}")
//    public ResponseEntity<?> handleDeleteMedicalReport(@PathVariable Long medicalRecordId)
//    {
//        medicalRecordService.deleteMedicalReport(medicalRecordId);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Deleted medicalRecord successfully")
//                        .build()
//        );
//    }
//
//    @PatchMapping("/{medicalRecordId}/assign")
//    public ResponseEntity<?> handleAssignMedicalReport(@PathVariable Long medicalRecordId)
//    {
//        medicalRecordService.assignMedicalReport(medicalRecordId);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Assigned medicalRecord successfully")
//                        .build()
//        );
//    }
//
//    @PatchMapping("/{medicalRecordId}/cancel")
//    public ResponseEntity<?> handleCancelMedicalReport(@PathVariable Long medicalRecordId)
//    {
//        medicalRecordService.cancelMedicalReport(medicalRecordId);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Cancelled medicalRecord successfully")
//                        .build()
//        );
//    }
}
