package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.UserRoleRequest;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.constants.Permission;
import com.ra.base_spring_boot.model.constants.RoleName;

import java.util.List;

public interface UserRoleService {
    List<Permission> showPermission(Long userId, RoleName roleName);

    UserRole assignRoleWithPermission(UserRoleRequest userRoleRequest);

    void revokePermission(Long userId, RoleName roleName, Permission permission);

    UserRole findByUserAndRole(Long userId, Long roleId);
}
