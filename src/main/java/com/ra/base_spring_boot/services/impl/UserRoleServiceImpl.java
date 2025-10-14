package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.UserRoleRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.UserRoleId;
import com.ra.base_spring_boot.model.constants.Permission;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.IUserRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.IRoleService;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {
    private final IUserRepository userRepository;
    private final IUserService userService;
    private final IRoleService roleService;
    private final UserRoleRepository userRoleRepository;


    @Override
    public UserRole assignRoleWithPermission(UserRoleRequest request) {
        User user = userService.findByUsername(request.getUserName());
        Role role = roleService.findByRoleName(request.getRoleName());
        UserRoleId userRoleId = new UserRoleId(user.getId(), role.getId(), request.getPermission());

        if (userRoleRepository.existsById(userRoleId)) {
            throw new HttpConflict("User already has this role with this permission");
        }

        UserRole userRole = UserRole.builder()
                .id(userRoleId)
                .user(user)
                .role(role)
                .permission(request.getPermission())
                .build();
        return userRoleRepository.save(userRole);
    }

    @Override
    public List<Permission> showPermission(Long userId, RoleName roleName) {
        return userRoleRepository.getPermissions(userId, roleName);
    }

    @Override
    public void revokePermission(Long userId, RoleName roleName, Permission permission) {
        userRoleRepository.removePermission(userId, roleName, permission);
    }

    public UserRole findByUserAndRole(Long userId, Long roleId) {
        return userRoleRepository.findByUser_IdAndRole_Id(userId,roleId).orElseThrow(()-> new HttpNotFound("User role not found"));
    }
}
