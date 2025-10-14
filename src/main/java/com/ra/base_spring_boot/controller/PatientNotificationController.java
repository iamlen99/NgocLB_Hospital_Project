package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.services.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient/notifications")
@RequiredArgsConstructor
public class PatientNotificationController {
    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<?> handleGetAllNotificationsByCurrentPatient(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(notificationService.getAllNotifications(page, size))
                        .build()
        );
    }

    @GetMapping("/{id}/read")
    public ResponseEntity<?> handleMarkAsRead(
            @PathVariable Long id)
    {
        notificationService.markAsRead(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Marked as read")
                        .build()
        );
    }
}
