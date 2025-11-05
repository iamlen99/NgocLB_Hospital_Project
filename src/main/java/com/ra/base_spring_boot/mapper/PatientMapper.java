package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.req.PatientProfileRequest;
import com.ra.base_spring_boot.dto.resp.PatientDetailResponse;
import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserProfile;
import com.ra.base_spring_boot.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PatientMapper {
    private final UserService userService;
    public PatientDetailResponse toDetailResponse(Patient patient)
    {
        return PatientDetailResponse.builder()
                .id(patient.getId())
                .patientCode(patient.getPatientCode())
                .fullName(patient.getFullName())
                .dateOfBirth(patient.getDateOfBirth())
                .gender(patient.getGender() ? "Male" : "Female")
                .address(patient.getAddress())
                .phone(patient.getPhone())
                .insuranceNumber(patient.getInsuranceNumber())
                .emergencyContact(patient.getEmergencyContact())
                .createdBy(patient.getCreatedBy() != null ? patient.getCreatedBy().getUsername() : null)
                .createdDate(patient.getCreatedDate())
                .updatedBy(patient.getUpdatedBy() != null ? patient.getUpdatedBy().getUsername() : null)
                .updatedDate(patient.getUpdatedDate())
                .build();
    }

    public PatientResponse toResponse(Patient patient)
    {
        return PatientResponse.builder()
                .id(patient.getId())
                .patientCode(patient.getPatientCode())
                .fullName(patient.getFullName())
                .dateOfBirth(patient.getDateOfBirth())
                .gender(patient.getGender() ? "Male" : "Female")
                .address(patient.getAddress())
                .phone(patient.getPhone())
                .build();
    }

    public Patient toEntity(PatientProfileRequest request)
    {
        User user = userService.findById(request.getUserId());
        return Patient.builder()
                .user(user)
                .fullName(request.getFullName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .address(request.getAddress())
                .phone(request.getPhone())
                .emergencyContact(request.getEmergencyContact())
                .build();
    }

    public UserProfile toUserProfile(PatientProfileRequest request)
    {
        return UserProfile.builder()
                .fullName(request.getFullName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .address(request.getAddress())
                .phone(request.getPhone())
                .build();
    }

    public void updatePatient(PatientProfileRequest request, Patient patient)
    {
        patient.setFullName(request.getFullName());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());
        patient.setAddress(request.getAddress());
        patient.setPhone(request.getPhone());
        patient.setEmergencyContact(request.getEmergencyContact());
    }

    public UserProfile updateProfile(PatientProfileRequest request, UserProfile userProfile)
    {
        userProfile.setFullName(request.getFullName());
        userProfile.setDateOfBirth(request.getDateOfBirth());
        userProfile.setGender(request.getGender());
        userProfile.setAddress(request.getAddress());
        userProfile.setPhone(request.getPhone());
        return userProfile;
    }
}
