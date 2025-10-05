package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.constants.Permission;

import java.util.List;

public interface UserRoleService {
    void assignRoleWithPermission(Long userId, Long roleId, Permission permission);

    List<Permission> showPermission(Long userId, Long roleId);

    void revokePermission(Long userId, Long roleId, Permission permission);

    UserRole findByUserAndRole(Long userId, Long roleId);
}
