package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.LabRequestDTO;
import com.ra.base_spring_boot.dto.resp.LabRequestResp;
import com.ra.base_spring_boot.model.LabRequest;
import com.ra.base_spring_boot.services.LabRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/doctor/lab-requests")
@RequiredArgsConstructor
public class DoctorLabRequestController {
    private final LabRequestService labRequestService;

    @PostMapping
    public ResponseEntity<?> LabRequest(@Valid @RequestBody LabRequestDTO request)
    {
        LabRequestResp labRequest = labRequestService.addLabRequest(request);
        return ResponseEntity.created(URI.create("/api/doctor/lab-requests/" + labRequest.getId()))
                .body(ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(labRequest)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> LabRequests(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(labRequestService.getAllLabRequests(page, size))
                        .build()
        );
    }
}
