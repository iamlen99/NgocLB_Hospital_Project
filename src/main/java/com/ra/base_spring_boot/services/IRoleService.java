package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.RoleRequest;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.constants.RoleName;

import java.util.List;

public interface IRoleService {
    Role findByRoleName(RoleName roleName);

    List<Role> getAllRoles();

    void addRole(RoleName roleName);

    void updateRole(Long roleId, RoleName newRoleName);

    void deleteRole(Long roleId);
}
