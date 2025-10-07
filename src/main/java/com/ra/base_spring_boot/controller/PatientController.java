package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping("/departments/{departmentId}")
    public ResponseEntity<?> handleGetAllPatientsByDepartment(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @PathVariable Long departmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientService.findAllByDepartmentId(departmentId, page, size))
                        .build()
        );
    }

    @GetMapping("/{patientId}/departments/{departmentId}")
    public ResponseEntity<?> handleGetPatientById(
            @PathVariable Long patientId,
            @PathVariable Long departmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientService.findByIdAndDepartmentId(patientId, departmentId))
                        .build()
        );
    }

//    @PutMapping("/{patientId}/departments/{departmentId}")
//    public ResponseEntity<?> handleUpdatePatient(
//            @Valid @RequestBody PatientRequest patientRequest,
//            @PathVariable Long departmentId,
//            @PathVariable Long patientId)
//    {
//        patientService.updatePatient(patientId,departmentId, patientRequest);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Updated patient successfully")
//                        .build()
//        );
//    }
//
//    @DeleteMapping("/patients/{patientId}")
//    public ResponseEntity<?> handleDeletePatient(@PathVariable Long patientId)
//    {
//        patientService.deletePatient(patientId);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Deleted patient successfully")
//                        .build()
//        );
//    }
//
//    @PatchMapping("/{patientId}/assign")
//    public ResponseEntity<?> handleAssignPatient(@PathVariable Long patientId)
//    {
//        patientService.assignPatient(patientId);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Assigned patient successfully")
//                        .build()
//        );
//    }
//
//    @PatchMapping("/{patientId}/cancel")
//    public ResponseEntity<?> handleCancelPatient(@PathVariable Long patientId)
//    {
//        patientService.cancelPatient(patientId);
//        return ResponseEntity.ok().body(
//                ResponseWrapper.builder()
//                        .status(HttpStatus.OK)
//                        .code(200)
//                        .data("Cancelled patient successfully")
//                        .build()
//        );
//    }
}
