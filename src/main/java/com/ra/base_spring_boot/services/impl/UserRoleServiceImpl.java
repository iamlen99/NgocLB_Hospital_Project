package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.UserRoleRequest;
import com.ra.base_spring_boot.dto.resp.UserRoleResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.UserRoleId;
import com.ra.base_spring_boot.model.constants.Permission;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.UserRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.RoleService;
import com.ra.base_spring_boot.services.UserService;
import com.ra.base_spring_boot.services.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {
    private final UserService userService;
    private final RoleService roleService;
    private final UserRoleRepository userRoleRepository;
    private final UserRepository userRepository;


    @Override
    public UserRoleResponse assignRoleWithPermission(UserRoleRequest request)
    {
        User user = userService.findByUsername(request.getUserName());
        Role role = roleService.findByRoleName(RoleName.valueOf(request.getRoleName()));
        Permission permissionEnum;
        try {
            permissionEnum = Permission.valueOf(request.getPermission());
        } catch (IllegalArgumentException e) {
            throw new HttpBadRequest("Invalid permission: " + request.getPermission());
        }

        UserRoleId userRoleId = new UserRoleId(user.getId(), role.getId(), permissionEnum.name());

        if (userRoleRepository.existsById(userRoleId)) {
            throw new HttpConflict("User already has this role with this permission");
        }

        UserRole userRole = UserRole.builder()
                .id(userRoleId)
                .user(user)
                .role(role)
                .permission(permissionEnum.name())
                .build();
        userRoleRepository.save(userRole);

        return UserRoleResponse.builder()
                .id(userRoleId)
                .username(user.getUsername())
                .roleName(role.getRoleName())
                .permission(permissionEnum.name())
                .build();
    }

    @Override
    public List<String> showPermission(Long userId, String roleName)
    {
        if(!userRepository.existsById(userId)) {
            throw new HttpNotFound("User not found");
        }
        if (!userRoleRepository.existsByUserIdAndRoleRoleName(userId, roleName)) {
            throw new HttpBadRequest("User doesn't have role: " + roleName);
        }
        return userRoleRepository.getPermissions(userId, roleName);
    }

    @Override
    public void revokePermission(Long userId, String roleName, String permission)
    {
        if(!userRepository.existsById(userId)) {
            throw new HttpNotFound("User not found");
        }
        if (!userRoleRepository.existsByUserIdAndRoleRoleName(userId, roleName)) {
            throw new HttpBadRequest("User doesn't have this role: " + roleName);
        }

        List<String> permissions = Optional.ofNullable(
                userRoleRepository.getPermissions(userId, roleName)
        ).orElse(Collections.emptyList());

        if(!permissions.contains(permission)){
            throw new HttpBadRequest("User doesn't have this permission");
        }
        userRoleRepository.removePermission(userId, roleName, permission);
    }

    public UserRole findByUserAndRole(Long userId, Long roleId)
    {
        return userRoleRepository.findByUser_IdAndRole_Id(userId,roleId)
                .orElseThrow(()-> new HttpNotFound("User role not found"));
    }
}
