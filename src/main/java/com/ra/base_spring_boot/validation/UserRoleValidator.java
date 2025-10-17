package com.ra.base_spring_boot.validation;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRoleValidator {
    private final UserRoleRepository userRoleRepository;

    public boolean isAdmin(User user) {
        Optional<UserRole> userRole = userRoleRepository.findByUserIdAndRole_RoleName(user.getId(), RoleName.ROLE_ADMIN.name());
        return userRole.isPresent();
    }

    public boolean isDoctor(User user) {
        Optional<UserRole> userRole = userRoleRepository.findByUserIdAndRole_RoleName(user.getId(), RoleName.ROLE_DOCTOR.name());
        return userRole.isPresent();
    }

    public boolean isPatient(User user) {
        Optional<UserRole> userRole = userRoleRepository.findByUserIdAndRole_RoleName(user.getId(), RoleName.ROLE_PATIENT.name());
        return userRole.isPresent();
    }
}
