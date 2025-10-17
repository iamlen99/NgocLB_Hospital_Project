package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.resp.RoleCreated;
import com.ra.base_spring_boot.dto.resp.RoleResponse;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.constants.RoleName;
import java.util.List;

public interface RoleService {
    Role findByRoleName(RoleName roleName);

    List<RoleResponse> getAllRoles();

    RoleCreated addRole(String roleName);

    void updateRole(Long roleId, String newRoleName);

    void deleteRole(Long roleId);
}
