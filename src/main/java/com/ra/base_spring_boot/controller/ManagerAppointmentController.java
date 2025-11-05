package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentDetailResponse;
import com.ra.base_spring_boot.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/manager/appointments")
@RequiredArgsConstructor
public class ManagerAppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping("/departments/{departmentId}")
    public ResponseEntity<?> handleCreateAppointment(
            @Valid @RequestBody AppointmentRequest appointmentRequest,
            @PathVariable Long departmentId)
    {
        AppointmentDetailResponse appointment = appointmentService.addAppointment(departmentId, appointmentRequest);
        return ResponseEntity.created(URI.create("/api/manager/appointments/" + appointment.getId()))
                .body(ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(appointment)
                        .build()
        );
    }

    @GetMapping("/departments/{departmentId}")
    public ResponseEntity<?> handleGetAllAppointmentsByDepartment(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @PathVariable Long departmentId)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(appointmentService.getAllAppointmentsByDepartmentId(departmentId, page, size))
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
                        .data(appointmentService.findAppointmentById(appointmentId))
                        .build()
        );
    }

    @PutMapping("/{appointmentId}/departments/{departmentId}")
    public ResponseEntity<?> handleUpdateAppointment(
            @Valid @RequestBody AppointmentRequest appointmentRequest,
            @PathVariable Long departmentId,
            @PathVariable Long appointmentId)
    {
        appointmentService.updateAppointment(appointmentId,departmentId, appointmentRequest);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated appointment successfully")
                        .build()
        );
    }

    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<?> handleDeleteAppointment(@PathVariable Long appointmentId)
    {
        appointmentService.deleteAppointment(appointmentId);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted appointment successfully")
                        .build()
        );
    }

    @PatchMapping("/{appointmentId}/assign")
    public ResponseEntity<?> handleAssignAppointment(@PathVariable Long appointmentId)
    {
        appointmentService.assignAppointment(appointmentId);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Assigned appointment successfully")
                        .build()
        );
    }

    @PatchMapping("/{appointmentId}/cancel")
    public ResponseEntity<?> handleCancelAppointment(@PathVariable Long appointmentId)
    {
        appointmentService.cancelAppointment(appointmentId);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Cancelled appointment successfully")
                        .build()
        );
    }
}
