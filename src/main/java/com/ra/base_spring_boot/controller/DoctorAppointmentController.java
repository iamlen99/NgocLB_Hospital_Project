package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor/appointments")
@RequiredArgsConstructor
public class DoctorAppointmentController {
    private final AppointmentService appointmentService;

    @GetMapping
    public ResponseEntity<?> handleGetAllAppointments(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(appointmentService.getAllAppointmentsByCurrentDoctor(page, size))
                        .build()
        );
    }

    @GetMapping("/{appointmentId}")
    public ResponseEntity<?> handleGetAppointmentById(
            @PathVariable Long appointmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(appointmentService.getAppointmentByIdAndCurrentDoctor(appointmentId))
                        .build()
        );
    }

    @PatchMapping("/{appointmentId}/status")
    public ResponseEntity<?> handleAssignAppointment(
            @PathVariable Long appointmentId,
            @RequestParam AppointmentStatus status)
    {
        appointmentService.changeAppointmentStatus(appointmentId, status);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Changed appointment successfully")
                        .build()
        );
    }
}
