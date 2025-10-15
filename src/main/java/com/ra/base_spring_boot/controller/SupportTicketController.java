package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.SupportTicketRequest;
import com.ra.base_spring_boot.model.SupportTicket;
import com.ra.base_spring_boot.services.SupportTicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/patient/support-ticket")
public class SupportTicketController {
    @Autowired
    private SupportTicketService supportTicketService;

    @PostMapping
    public ResponseEntity<?> createSupportTicket(@Valid @RequestBody SupportTicketRequest supportTicketRequest) {
        return ResponseEntity.created(URI.create("/api/patient/support-ticket")).body(
                ResponseWrapper.builder()
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .data(supportTicketService.create(supportTicketRequest))
                        .build()
        );
    }
}
