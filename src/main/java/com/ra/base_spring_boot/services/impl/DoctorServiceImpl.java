package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DoctorCreateRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.model.constants.Permission;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;
    private final DepartmentService departmentService;
    private final UserService userService;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserRoleService userRoleService;


    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new HttpNotFound("Doctor with id " + id + " not found!"));
    }

    public DoctorRequest findDoctorById(Long id) {
        Doctor doctor = findById(id);
        UserRole userRole = userRoleRepository.findUserRoleByUser_Id(id);
        RoleName roleName = null;
        if (userRole != null && userRole.getRole() != null) {
            roleName = RoleName.valueOf(String.valueOf(userRole.getRole().getRoleName()));
        }
        return DoctorRequest.builder()
                .id(doctor.getId())
                .doctorName(doctor.getUser().getUsername())
                .departmentName(doctor.getDepartment().getName())
                .roleName(roleName.name())
                .specialization(doctor.getSpecialization())
                .licenseNumber(doctor.getLicenseNumber())
                .build();
    }

    public Page<DoctorResponse> findAll(int page, int size) {
        return doctorRepository.findAll(PageRequest.of(page, size))
                .map(doctor -> {
                            String roleName = null;
                            if (doctor.getUser().getUserRoles() != null && !doctor.getUser().getUserRoles().isEmpty()) {
                                UserRole userRole = doctor.getUser().getUserRoles().iterator().next();
                                if (userRole != null && userRole.getRole() != null && userRole.getRole().getRoleName() != null) {
                                    roleName = userRole.getRole().getRoleName();
                                }
                            }
                            return new DoctorResponse(
                                    doctor.getId(),
                                    doctor.getUser().getUsername(),
                                    doctor.getDepartment().getId(),
                                    doctor.getDepartment().getName(),
                                    roleName
                            );
                        }

                );
    }

    public DoctorRequest create(DoctorCreateRequest doctorCreateRequest) {
        User user = userService.findById(doctorCreateRequest.getUserId());
        String licenseNumber = doctorCreateRequest.getLicenseNumber();
        Doctor doctorExist = doctorRepository.findDoctorByLicenseNumber(licenseNumber);
        if (doctorExist != null) {
            throw new HttpBadRequest("licenseNumber has already been set");
        }
        if (doctorCreateRequest.getRoleName() == null) {
            throw new HttpBadRequest("Enter the role name for the doctor or nurse");
        }
        Doctor doctor = Doctor.builder()
                .user(user)
                .department(departmentService.findById(doctorCreateRequest.getDepartmentId()))
                .licenseNumber(licenseNumber)
                .specialization(String.valueOf(doctorCreateRequest.getSpecialization()))
                .build();
        RoleName roleName;
        try {
            roleName = RoleName.valueOf(doctorCreateRequest.getRoleName());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new HttpBadRequest("Invalid role. Available: ROLE_DOCTOR or ROLE_NURSE");
        }
        if (!roleName.equals(RoleName.ROLE_DOCTOR) && !roleName.equals(RoleName.ROLE_NURSE)) {
            throw new HttpBadRequest("Available ROLE_DOCTOR or ROLE_NURSE");
        }
        Role role = roleRepository.findByRoleName(doctorCreateRequest.getRoleName()).orElseThrow(() -> new HttpNotFound("Role with name " + doctorCreateRequest.getRoleName() + " not found!"));
        UserRoleId userRoleId = new UserRoleId(user.getId(), role.getId(), Permission.VIEW_MEDICAL_RECORD.name());
        if (userRoleRepository.existsById(userRoleId)) {
            throw new HttpConflict("User already has this role with this permission");
        }
        UserRole userRole = UserRole.builder()
                .id(userRoleId)
                .user(user)
                .role(role)
                .build();
        userRoleRepository.save(userRole);
        Doctor newDoctor = doctorRepository.save(doctor);
        DoctorRequest newDoctorRequest = new DoctorRequest();
        newDoctorRequest.setId(newDoctor.getId());
        newDoctorRequest.setDoctorName(newDoctor.getUser().getUsername());
        newDoctorRequest.setDepartmentName(newDoctor.getDepartment().getName());
        newDoctorRequest.setSpecialization(newDoctor.getSpecialization());
        newDoctorRequest.setLicenseNumber(newDoctor.getLicenseNumber());
        newDoctorRequest.setDepartmentId(newDoctor.getDepartment().getId());
        newDoctorRequest.setUserId(newDoctor.getUser().getId());
        newDoctorRequest.setRoleName(role.getRoleName());
        return newDoctorRequest;
    }

    public DoctorRequest update(DoctorCreateRequest doctorCreateRequest, Long id) {
        Doctor doctorUpdate = findById(id);
        String licenseNumber = doctorCreateRequest.getLicenseNumber();

        if (doctorUpdate.getLicenseNumber().equals(licenseNumber)) {
            doctorUpdate.setLicenseNumber(doctorCreateRequest.getLicenseNumber());
        } else {
            Doctor doctorExist = doctorRepository.findDoctorByLicenseNumber(licenseNumber);
            if (doctorExist != null) {
                throw new HttpBadRequest("licenseNumber has already been set");

            }
        }

        if (doctorCreateRequest.getUserId() != null) {
            throw new HttpBadRequest("Can't change your user ID");
        }
        doctorUpdate.setDepartment(departmentService.findById(doctorCreateRequest.getDepartmentId()));
        doctorUpdate.setSpecialization(doctorCreateRequest.getSpecialization());
        doctorUpdate.setLicenseNumber(doctorCreateRequest.getLicenseNumber());
        UserRole userRole = userRoleRepository.findUserRoleByUser_Id(doctorUpdate.getUser().getId());
        if (userRole == null) {
            throw new HttpNotFound("UserRole not found");
        }
        RoleName roleName = RoleName.valueOf(userRoleService.findByUserAndRole(doctorUpdate.getUser().getId(), userRole.getRole().getId()).getRole().getRoleName());
        if (doctorCreateRequest.getRoleName() != null) {
            throw new HttpBadRequest("Can't update role");
        }
        Doctor doctorSaved = doctorRepository.save(doctorUpdate);
        DoctorRequest response = new DoctorRequest();
        response.setId(doctorSaved.getId());
        response.setDoctorName(doctorSaved.getUser().getUsername());
        response.setDepartmentId(doctorSaved.getDepartment().getId());
        response.setDepartmentName(doctorSaved.getDepartment().getName());
        response.setSpecialization(doctorSaved.getSpecialization());
        response.setLicenseNumber(doctorSaved.getLicenseNumber());
        response.setUserId(doctorSaved.getUser().getId());
        response.setRoleName(roleName.name());

        return response;
    }

    public void delete(Long id) {
        if (doctorRepository.findById(id).isPresent()) {
            doctorRepository.deleteById(id);
        }
    }
}

