package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.RoleRequest;
import com.ra.base_spring_boot.dto.resp.RoleCreated;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.services.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/roles")
@RequiredArgsConstructor
public class AdminRoleController {
    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<?> handleCreateRole(@Valid @RequestBody RoleRequest roleRequest) {
        RoleCreated role = roleService.addRole(roleRequest.getRoleName());
        return ResponseEntity.created(URI.create("/api/admin/roles/" + role.getRoleId())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(role)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> handleGetAllRoles() {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(roleService.getAllRoles())
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> handleUpdateRole(
            @Valid @RequestBody RoleRequest roleRequest,
            @PathVariable Long id) {
        roleService.updateRole(id, roleRequest.getRoleName());
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Updated role successfully")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> handleDeleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Deleted role successfully")
                        .build()
        );
    }
}
