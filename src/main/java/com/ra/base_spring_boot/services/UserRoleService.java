package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.UserRoleRequest;
import com.ra.base_spring_boot.dto.resp.UserRoleResponse;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.constants.Permission;
import com.ra.base_spring_boot.model.constants.RoleName;

import java.util.List;

public interface UserRoleService {
    List<String> showPermission(Long userId, String roleName);

    UserRoleResponse assignRoleWithPermission(UserRoleRequest userRoleRequest);

    void revokePermission(Long userId, String roleName, String permission);

    UserRole findByUserAndRole(Long userId, Long roleId);
}
