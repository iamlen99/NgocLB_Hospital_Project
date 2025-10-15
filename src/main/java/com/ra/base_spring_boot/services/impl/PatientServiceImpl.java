package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.InsuranceNumberRequest;
import com.ra.base_spring_boot.dto.req.PatientProfileRequest;
import com.ra.base_spring_boot.dto.resp.PatientProfile;
import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.file_storage.CloudinaryService;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserProfile;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.repository.UserProfileRepository;
import com.ra.base_spring_boot.services.UserService;
import com.ra.base_spring_boot.services.PatientService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final UserService userService;
    private final PatientRepository patientRepository;
    private final UserRoleValidator userRoleValidator;
    private final UserProfileRepository userProfileRepository;
    private final CloudinaryService cloudinaryService;

    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
    }

    @Override
    public PatientProfile findByPatientId(Long patientId) {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(currentUser) || !currentUser.getId().equals(patientId)) {
            throw new HttpForbidden("You are not allowed to perform this action!");
        }
        return patientRepository.findPatientById(patientId)
                .orElseThrow(() -> new HttpNotFound("Patient with id " + patientId + " not found!"));
    }

    public Page<PatientResponse> findAllByDepartmentId(Long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return patientRepository.findAllPatientsByDepartmentId(departmentId, AppointmentStatus.CONFIRMED,pageable);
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

    @Override
    public void updatePatient(Long patientId, PatientProfileRequest request) {
        Patient existingPatient = findById(patientId);
        existingPatient.setFullName(request.getFullName());
        existingPatient.setDateOfBirth(request.getDateOfBirth());
        existingPatient.setGender(request.getGender());
        existingPatient.setAddress(request.getAddress());
        existingPatient.setPhone(request.getPhone());
        existingPatient.setEmergencyContact(request.getEmergencyContact());

        UserProfile userProfile = userProfileRepository.findById(patientId)
                .orElseThrow(() -> new HttpNotFound("User with id " + patientId + " not found!"));

        if (request.getAvatarFile() != null) {
            String avatarUrl;
            try {
                avatarUrl = cloudinaryService.uploadImage(request.getAvatarFile());
            } catch (IOException e) {
                throw new HttpBadRequest("File upload failed");
            }
            userProfile.setAvatarUrl(avatarUrl);
        }
        patientRepository.save(existingPatient);
    }

    @Override
    public void updatePatientInsuranceNumber(Long patientId, InsuranceNumberRequest request)
    {
        Patient existingPatient = findById(patientId);
        if (
                !Objects.equals(request.getInsuranceNumber(), existingPatient.getInsuranceNumber())
                && patientRepository.existsByInsuranceNumber(request.getInsuranceNumber()))
        {
            throw new HttpConflict("Insurance number already exists!");
        }
        existingPatient.setInsuranceNumber(request.getInsuranceNumber());
        patientRepository.save(existingPatient);
    }
}
