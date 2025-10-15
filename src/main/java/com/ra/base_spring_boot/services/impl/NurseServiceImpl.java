package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.*;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NurseServiceImpl implements NurseService {
    private final PatientRepository patientRepository;

    public Page<PatientResponse> findAllPatientInDepartment(int page, int size, Long departmentId) {
        return patientRepository.findAllPatientsByDepartmentId(departmentId, AppointmentStatus.CONFIRMED, PageRequest.of(page, size));
    }

    public Optional<Patient> findPatientById(Long id, Long departmentId) {
        return patientRepository.findPatientByIdAndDepartmentId(id, departmentId);
    }

}
