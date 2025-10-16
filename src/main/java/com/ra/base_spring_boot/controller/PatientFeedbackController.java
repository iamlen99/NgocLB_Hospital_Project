package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.FeedbackRequest;
import com.ra.base_spring_boot.services.FeedbackService;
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
@RequestMapping("/api/patient/feedback")
public class PatientFeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody FeedbackRequest feedbackRequest) {
        return ResponseEntity.created(URI.create("/api/patient/feedback")).body(
                ResponseWrapper.builder()
                        .data(feedbackService.create(feedbackRequest))
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .build()
        );
    }
}
