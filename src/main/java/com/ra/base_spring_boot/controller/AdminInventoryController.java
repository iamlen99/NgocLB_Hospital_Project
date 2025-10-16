package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.InventoryLogRequest;
import com.ra.base_spring_boot.services.InventoryLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/inventory")
@RequiredArgsConstructor
public class AdminInventoryController
{
    private final InventoryLogService inventoryLogService;

    @PostMapping
    public ResponseEntity<?> handleCreateInventoryLog(@Valid @RequestBody InventoryLogRequest request)
    {
        inventoryLogService.logInventoryTransaction(request);
        return ResponseEntity.created(URI.create("api/admin/inventory")).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data("Created new inventoryLog successfully")
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllInventoryLogs(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(inventoryLogService.getInventoryLogs(page, size))
                        .build()
        );
    }
}
