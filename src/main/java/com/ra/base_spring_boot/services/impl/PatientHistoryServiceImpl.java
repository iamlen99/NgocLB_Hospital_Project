package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.PatientHistoryResponse;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.repository.PatientHistoryRepository;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.PatientHistoryService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PatientHistoryServiceImpl implements PatientHistoryService {
    private final IUserService userService;
    private final UserRoleValidator userRoleValidator;
    private final PatientHistoryRepository patientHistoryRepository;

    @Override
    public PatientHistoryResponse findByCurrentPatient() {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if(userRoleValidator.isPatient(currentUser)) {
            return patientHistoryRepository.findByCurrentPatient(currentUser.getId())
                    .orElseThrow(() -> new HttpNotFound("Patient not found"));
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }
}
