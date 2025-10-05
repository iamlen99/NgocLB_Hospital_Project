package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.UserRoleId;
import com.ra.base_spring_boot.model.constants.Permission;
import com.ra.base_spring_boot.repository.IRoleRepository;
import com.ra.base_spring_boot.repository.IUserRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {
    private final IUserRepository userRepository;
    private final IRoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;


    @Override
    public void assignRoleWithPermission(Long userId, Long roleId, Permission permission) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new HttpNotFound("User not found"));
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new HttpNotFound("Role not found"));
        UserRoleId userRoleId = new UserRoleId(userId, roleId, permission);

        if (userRoleRepository.existsById(userRoleId)) {
            throw new HttpConflict("User already has this role with this permission");
        }

        UserRole userRole = UserRole.builder()
                .id(userRoleId)
                .user(user)
                .role(role)
                .permission(permission)
                .build();
        userRoleRepository.save(userRole);
    }

    @Override
    public List<Permission> showPermission(Long userId, Long roleId) {
        return userRoleRepository.getPermissions(userId, roleId);
    }

    @Override
    public void revokePermission(Long userId, Long roleId, Permission permission) {
        userRoleRepository.removePermission(userId, roleId, permission);
    }

    public UserRole findByUserAndRole(Long userId, Long roleId) {
        return userRoleRepository.findByUser_IdAndRole_Id(userId,roleId).orElseThrow(()-> new HttpNotFound("User role not found"));
    }
}
