package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.InsuranceNumberRequest;
import com.ra.base_spring_boot.dto.req.PatientProfileRequest;
import com.ra.base_spring_boot.dto.resp.PatientDetailResponse;
import com.ra.base_spring_boot.dto.resp.PatientProfile;
import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.file_storage.CloudinaryService;
import com.ra.base_spring_boot.mapper.PatientMapper;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserProfile;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.repository.DoctorRepository;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.repository.UserProfileRepository;
import com.ra.base_spring_boot.services.UserService;
import com.ra.base_spring_boot.services.PatientService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientServiceImpl implements PatientService {
    private final UserService userService;
    private final PatientRepository patientRepository;
    private final UserRoleValidator userRoleValidator;
    private final UserProfileRepository userProfileRepository;
    private final CloudinaryService cloudinaryService;
    private final PatientMapper patientMapper;
    private final DoctorRepository doctorRepository;

    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
    }

    @Override
    public PatientDetailResponse findByPatientId(Long patientId) {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!currentUser.getId().equals(patientId)) {
            throw new HttpForbidden("You are not allowed to perform this action!");
        }
        Patient patient = findById(patientId);
        return patientMapper.toDetailResponse(patient);
    }

    private String getAvatarUrl(String currentAvatar, MultipartFile file) {
        if (file != null && !file.isEmpty()) {
            try {
                return cloudinaryService.uploadImage(file);
            } catch (IOException e) {
                throw new HttpBadRequest("File upload failed");
            }
        }
        return currentAvatar;
    }

    public Page<PatientResponse> findAllByDepartmentId(Long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return patientRepository.findPatientsByDepartmentId(departmentId, AppointmentStatus.CONFIRMED,pageable)
                .map(patientMapper::toResponse);
    }

    @Override
    public Page<PatientResponse> findAllByCurrentDoctor(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            Doctor doctor = doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new HttpNotFound("Doctor with user id " + user.getId() + " not found!"));
            return patientRepository.findAllPatientsByCurrentDoctor(doctor.getId(), pageable);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    public PatientDetailResponse findByIdAndDepartmentId(Long id, Long departmentId) {
        Patient patient = patientRepository.findPatientByIdAndDepartmentId(id, departmentId)
                .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
        return patientMapper.toDetailResponse(patient);
    }

    @Override
    public Patient findByIdAndCurrentDoctor(Long id) {
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            Doctor doctor = doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new HttpNotFound("Doctor with user id " + user.getId() + " not found!"));

            return patientRepository.findPatientByIdAndCurrentDoctorId(id, doctor.getId())
                    .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
//            return findByPatientId(id);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    @Override
    public void updatePatient(Long patientId, PatientProfileRequest request)
    {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!currentUser.getId().equals(patientId)) {
            throw new HttpForbidden("You are not allowed to perform this operation");
        }

        Patient existingPatient = findById(patientId);
        patientMapper.updatePatient(request, existingPatient);
        patientRepository.save(existingPatient);

        Optional<UserProfile> userProfileOptional = userProfileRepository.findByUserId(patientId);
        UserProfile userProfile;
        if (userProfileOptional.isEmpty()) {
            User user = userService.findById(patientId);
            userProfile = patientMapper.toUserProfile(request);
            userProfile.setUser(user);
            userProfile.setId(patientId);
        } else {
            userProfile = patientMapper.updateProfile(request, userProfileOptional.get());
        }

        String avatarUrl = getAvatarUrl(userProfile.getAvatarUrl(), request.getAvatarFile());

        userProfile.setAvatarUrl(avatarUrl);
        userProfileRepository.save(userProfile);
    }

    @Override
    public void updatePatientInsuranceNumber(Long patientId, InsuranceNumberRequest request)
    {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!currentUser.getId().equals(patientId)) {
            throw new HttpForbidden("You are not allowed to perform this operation");
        }
        Patient existingPatient = findById(patientId);
        if (!Objects.equals(request.getInsuranceNumber(), existingPatient.getInsuranceNumber())
                && patientRepository.existsByInsuranceNumber(request.getInsuranceNumber())){
            throw new HttpConflict("Insurance number already exists!");
        }
        existingPatient.setInsuranceNumber(request.getInsuranceNumber());
        patientRepository.save(existingPatient);
    }
}
