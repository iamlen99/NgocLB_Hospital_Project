package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.report.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/manager/reports")
@RequiredArgsConstructor
public class ManagerReportController {
    private final PatientReportService patientReportService;
    private final DoctorReportService doctorReportService;
    private final AppointmentReportService appointmentReportService;
    private final DrugReportService drugReportService;

    @GetMapping("/patients")
    public ResponseEntity<?> handlePatientsReport() {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientReportService.getPatientReport())
                        .build()
        );
    }

    @GetMapping("/doctors")
    public ResponseEntity<?> handleDoctorsReport() {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(doctorReportService.getDoctorReport())
                        .build()
        );
    }

    @GetMapping("/appointments")
    public ResponseEntity<?> handleAppointmentsReport() {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(appointmentReportService.getAppointmentReport())
                        .build()
        );
    }

    @GetMapping("/drugs")
    public ResponseEntity<?> handleDrugsReport() {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(drugReportService.getDrugReport())
                        .build()
        );
    }
}

