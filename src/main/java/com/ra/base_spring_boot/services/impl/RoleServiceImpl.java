package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.RoleCreated;
import com.ra.base_spring_boot.dto.resp.RoleResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.RoleRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    @Override
    public Role findByRoleName(RoleName roleName) {
        return roleRepository.findByRoleName(roleName.name())
                .orElseThrow(() -> new HttpNotFound("Role not found"));
    }

    @Override
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(role -> new RoleResponse(
                        role.getId(),
                        role.getRoleName(),
                        role.getCreatedBy() != null ? role.getCreatedBy().getUsername() : null,
                        role.getCreatedDate(),
                        role.getUpdatedBy() != null ? role.getUpdatedBy().getUsername() : null,
                        role.getUpdatedDate()))
                .collect(Collectors.toList());
    }

    @Override
    public RoleCreated addRole(String roleName) {
        RoleName roleNameEnum;
        try {
            roleNameEnum = RoleName.valueOf(roleName);
        }  catch (IllegalArgumentException e) {
            throw new HttpBadRequest("Invalid role name: " + roleName);
        }

        if (roleRepository.findByRoleName(roleNameEnum.name()).isPresent()) {
            throw new HttpConflict("Role already exists");
        }
        Role role = Role.builder()
                .roleName(roleNameEnum.name())
                .build();
        roleRepository.save(role);
        return RoleCreated.builder()
                .roleId(role.getId())
                .roleName(roleNameEnum.name())
                .createdBy(role.getCreatedBy().getUsername())
                .createdDate(role.getCreatedDate())
                .build();
    }

    @Override
    public void updateRole(Long roleId, String newRoleName) {
        Role existingRole = roleRepository.findById(roleId)
                .orElseThrow(() -> new HttpNotFound("Role not found"));
        RoleName roleNameEnum;

        try {
            roleNameEnum = RoleName.valueOf(newRoleName);
        }catch (IllegalArgumentException e) {
            throw new HttpBadRequest("Invalid role name: " + newRoleName);
        }

        if (!existingRole.getRoleName().equals(newRoleName) &&
                roleRepository.findByRoleName(roleNameEnum.name()).isPresent()) {
            throw new HttpConflict("Role already exists");
        }
        existingRole.setRoleName(roleNameEnum.name());
        roleRepository.save(existingRole);
    }

    @Override
    public void deleteRole(Long roleId) {
        Role roleToDelete = roleRepository.findById(roleId)
                .orElseThrow(() -> new HttpNotFound("role not found"));
        if(userRoleRepository.existsByRoleId(roleId)){
            throw new HttpForbidden("One or more users currently have this role, cannot be deleted");
        }
        roleRepository.delete(roleToDelete);
    }
}
