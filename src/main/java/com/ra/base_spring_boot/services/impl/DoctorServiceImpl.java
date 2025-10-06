package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.repository.IDoctorRepository;
import com.ra.base_spring_boot.repository.IRoleRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.IDepartmentService;
import com.ra.base_spring_boot.services.IDoctorService;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Locale;

@Service
public class DoctorServiceImpl implements IDoctorService {
    @Autowired
    private IDoctorRepository doctorRepository;
    @Autowired
    private IDepartmentService departmentService;
    @Autowired
    private IUserService userService;
    @Autowired
    private IRoleRepository roleRepository;
    @Autowired
    private UserRoleRepository userRoleRepository;
    @Autowired
    private UserRoleService userRoleService;

    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new HttpNotFound("Doctor with id " + id + " not found!"));
    }

    public Page<DoctorRequest> findAll(int page, int size) {
        return doctorRepository.findAll(PageRequest.of(page, size))
                .map(
                        doctor -> new DoctorRequest(
                                doctor.getId(),
                                doctor.getUser().getUsername(),
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName(),
                                doctor.getSpecialization(),
                                doctor.getLicenseNumber()
                        )
                );
    }

    public Doctor create(DoctorRequest doctorRequest, Long roleId) {
        Doctor doctor = new Doctor();
        doctor.setUser(userService.findById(doctorRequest.getId()));
        doctor.setDepartment(departmentService.findById(doctorRequest.getDepartmentId()));
        doctor.setCreatedBy(userService.getAuthenticatedUser().getUser());
        doctor.setCreatedDate(LocalDateTime.now());
        Doctor newDoctor = doctorRepository.save(doctor);
        if (roleId != null) {
            Role role = roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role with id " + roleId + " not found!"));
            if (role != null) {
                UserRole userRole = new UserRole();
                userRole.setRole(role);
                userRole.setUser(newDoctor.getUser());
                userRoleRepository.save(userRole);
            }
        }
        return newDoctor;
    }

    public Doctor update(DoctorRequest doctorRequest, Long id, Long roleId) {
        Doctor doctorUpdate = findById(id);
        doctorUpdate.setDepartment(departmentService.findById(doctorRequest.getDepartmentId()));
        doctorUpdate.setUser(userService.findById(doctorRequest.getId()));
        doctorUpdate.setSpecialization(doctorRequest.getSpecialization());
        doctorUpdate.setLicenseNumber(doctorRequest.getLicenseNumber());
        doctorUpdate.setUpdatedBy(userService.getAuthenticatedUser().getUser());
        doctorUpdate.setUpdatedDate(LocalDateTime.now());
        Doctor doctorSaved = doctorRepository.save(doctorUpdate);
        if (roleId != null) {
            UserRole userRole = userRoleService.findByUserAndRole(id, roleId);
            if (userRole != null) {
                userRole.setUser(doctorUpdate.getUser());
                userRole.setRole(roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role with id " + roleId + " not found!")));
                userRoleRepository.save(userRole);
            } else {
                UserRole newUserRole = new UserRole();
                newUserRole.setUser(doctorUpdate.getUser());
                newUserRole.setRole(roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role with id " + roleId + " not found!")));
                userRoleRepository.save(newUserRole);
            }
        }
        return doctorSaved;
    }

    public void delete(Long id) {
        if (doctorRepository.findById(id).isPresent()) {
            doctorRepository.deleteById(id);
        }
    }

}
