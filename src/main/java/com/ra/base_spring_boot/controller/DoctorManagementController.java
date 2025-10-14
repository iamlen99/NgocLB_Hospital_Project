package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.DoctorEvaluationRequest;
import com.ra.base_spring_boot.dto.req.WeeklyScheduleUpdate;
import com.ra.base_spring_boot.services.IDoctorManagementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/manager/staff")
public class DoctorManagementController {
    @Autowired
    private IDoctorManagementService doctorManagementService;

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<?> getDoctor(@PathVariable Long departmentId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(doctorManagementService.findAllDoctorsWithDepartment(page, size, departmentId))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @GetMapping("/department/{departmentId}/doctor/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Long departmentId, @PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(doctorManagementService.findByDoctorId(id, departmentId))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PostMapping("/department/{departmentId}/doctor/{doctorId}/schedule")
    public ResponseEntity<?> createWeeklySchedule(@PathVariable Long departmentId, @Valid @RequestBody WeeklyScheduleUpdate weeklyScheduleUpdate, @PathVariable Long doctorId) {
        return ResponseEntity.created(URI.create("/api/manager/staff/departments/" + departmentId + "/doctor/" + doctorId + "/schedule")).body(
                ResponseWrapper.builder()
                        .data(doctorManagementService.updateWeeklySchedule(doctorId, weeklyScheduleUpdate, departmentId))
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .build()
        );
    }

    @PostMapping("/department/{departmentId}/doctor/{doctorId}/evaluation")
    public ResponseEntity<?> createEvaluation(@PathVariable Long departmentId,@Valid @RequestBody DoctorEvaluationRequest doctorEvaluationRequest, @PathVariable Long doctorId) {
        return ResponseEntity.created(URI.create("/api/manager/staff/departments/" + departmentId + "/doctor/" + doctorId + "/evaluation")).body(
                ResponseWrapper.builder()
                        .data(doctorManagementService.createEvaluation(doctorId, doctorEvaluationRequest, departmentId))
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .build()
        );
    }

    @DeleteMapping("/{evaluationId}")
    public ResponseEntity<?> deleteEvaluation(@PathVariable Long evaluationId) {
        doctorManagementService.deleteEvaluation(evaluationId);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data("Evaluation deleted")
                        .build()
        );
    }
}
