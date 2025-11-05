package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.DrugRequest;
import com.ra.base_spring_boot.dto.resp.DrugDetailResponse;
import com.ra.base_spring_boot.services.DrugService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/drugs")
@RequiredArgsConstructor
public class AdminDrugController
{
    private final DrugService drugService;

    @PostMapping
    public ResponseEntity<?> handleCreateDrug(@Valid @RequestBody DrugRequest drugRequest)
    {
        DrugDetailResponse drug = drugService.addDrug(drugRequest);
        return ResponseEntity.created(URI.create("/api/admin/drugs/" + drug.getId())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(drug)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> handleGetDrugById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(drugService.findDetailById(id))
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllDrugs(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(drugService.getAllDrugs(page, size))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> handleUpdateDrug(
            @Valid @RequestBody DrugRequest drugRequest,
            @PathVariable Long id)
    {
        drugService.updateDrug(id, drugRequest);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated drug successfully")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> handleDeleteDrug(@PathVariable Long id)
    {
        drugService.deleteDrug(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted drug successfully")
                        .build()
        );
    }
}
