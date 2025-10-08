package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.PatientService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final IUserService userService;
    private final PatientRepository patientRepository;
    private final UserRoleValidator  userRoleValidator;

    public Patient findById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
    }

    public Page<PatientResponse> findAllByDepartmentId(Long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return patientRepository.findAllPatientsByDepartmentId(departmentId, pageable);
    }

    @Override
    public Page<PatientResponse> findAllByCurrentDoctor(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            return patientRepository.findAllPatientsByCurrentDoctor(user.getId(), pageable);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    public Patient findByIdAndDepartmentId(Long id, Long departmentId) {
        return patientRepository.findPatientByIdAndDepartmentId(id, departmentId)
                .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
    }

    @Override
    public Patient findByIdAndCurrentDoctor(Long id) {
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            return patientRepository.findPatientByIdAndCurrentDoctorId(id, user.getId())
                    .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }
}
