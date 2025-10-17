package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.DoctorCreateRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.services.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/staff")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public ResponseEntity<?> listAllDoctors(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int pageSize) {
        Page<DoctorResponse> doctorPage = doctorService.findAll(page, pageSize);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(doctorPage.getContent())
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> createDoctor(@Valid @RequestBody DoctorCreateRequest doctorCreateRequest, @RequestParam(required = false) Long roleId) {
        return ResponseEntity.created(URI.create("/api/admin/staff")).body(
                ResponseWrapper.builder()
                        .data(doctorService.create(doctorCreateRequest))
                        .code(201)
                        .status(HttpStatus.CREATED)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(doctorService.findDoctorById(id))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateDoctor(@PathVariable Long id, @Valid @RequestBody DoctorCreateRequest doctorCreateRequest) {
        doctorCreateRequest.setId(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(doctorService.update(doctorCreateRequest, id))
                        .code(200)
                        .status(HttpStatus.OK)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("The doctor has been deleted")
                        .build()
        );
    }
}
