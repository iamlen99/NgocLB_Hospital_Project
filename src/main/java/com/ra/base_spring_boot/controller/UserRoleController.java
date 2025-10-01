package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.PermissionRequest;
import com.ra.base_spring_boot.services.UserRoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/admin/permissions")
@RequiredArgsConstructor
public class UserRoleController {
    private final UserRoleService userRoleService;

    @PostMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> handleAssignRoleWithPermission(
            @Valid @RequestBody PermissionRequest permissionRequest,
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        userRoleService.assignRoleWithPermission(userId, roleId, permissionRequest.getPermission());
        return ResponseEntity.created(URI.create("api/admin/permissions/user/{userId}/role/{roleId}")).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data("Added new permission successfully")
                        .build()
        );
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> handleGetAllRoles(
            @PathVariable Long userId,
            @PathVariable Long roleId
    ) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(userRoleService.showPermission(userId, roleId))
                        .build()
        );
    }

    @DeleteMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> handleRevokePermission(
            @Valid @RequestBody PermissionRequest permissionRequest,
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        userRoleService.revokePermission(userId, roleId, permissionRequest.getPermission());
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Revoked permission successfully")
                        .build()
        );
    }
}
