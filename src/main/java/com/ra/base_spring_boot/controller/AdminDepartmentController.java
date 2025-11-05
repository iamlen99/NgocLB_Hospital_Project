package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.DepartmentRequest;
import com.ra.base_spring_boot.dto.resp.DepartmentDetailResponse;
import com.ra.base_spring_boot.model.Department;
import com.ra.base_spring_boot.services.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/departments")
@RequiredArgsConstructor
public class AdminDepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<?> handleCreateDepartment(@Valid @RequestBody DepartmentRequest departmentRequest)
    {
        DepartmentDetailResponse department = departmentService.addDepartment(departmentRequest);
        return ResponseEntity.created(URI.create("api/admin/departments/" + department.getDepartmentId())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(department)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllDepartments(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(departmentService.getAllDepartments(page, size))
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> handleGetDepartmentById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(departmentService.findDepartmentById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> handleUpdateDepartment(
            @Valid @RequestBody DepartmentRequest departmentRequest,
            @PathVariable Long id)
    {
        departmentService.updateDepartment(id, departmentRequest);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated department successfully")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> handleDeleteDepartment(@PathVariable Long id)
    {
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted department successfully")
                        .build()
        );
    }
}
