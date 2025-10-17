package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.PermissionRequest;
import com.ra.base_spring_boot.dto.req.UserRoleRequest;
import com.ra.base_spring_boot.dto.resp.UserRoleResponse;
import com.ra.base_spring_boot.model.constants.RoleName;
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
public class AdminUserRoleController {
    private final UserRoleService userRoleService;

    @PostMapping
    public ResponseEntity<?> handleAssignRoleWithPermission(
            @Valid @RequestBody UserRoleRequest request) {
        UserRoleResponse userRole = userRoleService.assignRoleWithPermission(request);
        return ResponseEntity.created(URI.create("api/admin/permissions/user/" + userRole.getId() +
                "/role/" + userRole.getRoleName())).body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(userRole)
                        .build()
        );
    }

    @GetMapping("/user/{userId}/role/{roleName}")
    public ResponseEntity<?> handleGetAllPermissions(
            @PathVariable Long userId,
            @PathVariable String roleName
    ) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(userRoleService.showPermission(userId, roleName))
                        .build()
        );
    }

    @DeleteMapping("/user/{userId}/role/{roleName}")
    public ResponseEntity<?> handleRevokePermission(
            @Valid @RequestBody PermissionRequest permissionRequest,
            @PathVariable Long userId,
            @PathVariable String roleName)
    {
        userRoleService.revokePermission(userId, roleName, permissionRequest.getPermission());
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data("Revoked permission successfully")
                        .build()
        );
    }
}
