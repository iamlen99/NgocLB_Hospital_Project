package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.report.AppointmentReportService;
import com.ra.base_spring_boot.services.report.DoctorReportService;
import com.ra.base_spring_boot.services.report.FinanceReportService;
import com.ra.base_spring_boot.services.report.PatientReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/reports")
@RequiredArgsConstructor
public class AdminReportController {
    private final PatientReportService patientReportService;
    private final DoctorReportService doctorReportService;
    private final AppointmentReportService appointmentReportService;
    private final FinanceReportService financeReportService;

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

    @GetMapping("/finance")
    public ResponseEntity<?> handleFinanceReport() {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(financeReportService.getFinanceReport())
                        .build()
        );
    }
}

