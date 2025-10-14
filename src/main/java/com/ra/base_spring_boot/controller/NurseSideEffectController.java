package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.SideEffectReportRequest;
import com.ra.base_spring_boot.services.NurseSideEffectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/nurse/medication-orders/{id}/side-effect")
public class NurseSideEffectController {
    @Autowired
    private NurseSideEffectService nurseSideEffectService;

    @PostMapping
    public ResponseEntity<?> createSideEffect(@Valid @RequestBody SideEffectReportRequest sideEffectReportRequest, @PathVariable Long id) {
        return ResponseEntity.created(URI.create("/api/nurse/medication-orders/{id}/side-effect")).body(
                ResponseWrapper.builder()
                        .data(nurseSideEffectService.createSideEffectReport(sideEffectReportRequest, id))
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .build()
        );
    }
}
