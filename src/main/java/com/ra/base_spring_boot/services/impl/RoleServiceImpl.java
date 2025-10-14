package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.IRoleRepository;
import com.ra.base_spring_boot.services.IRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService {
    private final IRoleRepository roleRepository;

    @Override
    public Role findByRoleName(RoleName roleName) {
        return roleRepository.findByRoleName(roleName).orElseThrow(() -> new HttpNotFound("Role not found"));
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public void addRole(RoleName roleName) {
        if (roleRepository.findByRoleName(roleName).isPresent()) {
            throw new HttpConflict("Role already exists");
        }
        Role role = Role.builder()
                .roleName(roleName)
                .build();
        roleRepository.save(role);
    }

    @Override
    public void updateRole(Long roleId, RoleName newRoleName) {
        Role existingRole = roleRepository.findById(roleId)
                .orElseThrow(() -> new HttpNotFound("Role not found"));
        if (!existingRole.getRoleName().equals(newRoleName) &&
                roleRepository.findByRoleName(newRoleName).isPresent()) {
            throw new HttpConflict("Role already exists");
        }
        existingRole.setRoleName(newRoleName);
        roleRepository.save(existingRole);
    }

    @Override
    public void deleteRole(Long roleId) {
        Role roleToDelete = roleRepository.findById(roleId)
                .orElseThrow(() -> new HttpNotFound("role not found"));
        roleRepository.delete(roleToDelete);
    }
}
