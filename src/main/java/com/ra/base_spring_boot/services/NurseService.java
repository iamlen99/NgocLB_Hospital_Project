package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.model.Patient;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface NurseService {
    Page<PatientResponse> findAllPatientInDepartment(int page, int size, Long departmentId);

    Optional<Patient> findPatientById(Long id, Long departmentId);

}
