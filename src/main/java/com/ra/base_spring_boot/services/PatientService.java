package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.InsuranceNumberRequest;
import com.ra.base_spring_boot.dto.req.PatientProfileRequest;
import com.ra.base_spring_boot.dto.resp.PatientDetailResponse;
import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.model.Patient;
import org.springframework.data.domain.Page;

public interface PatientService {
    Patient findById(Long id);
    PatientDetailResponse findByPatientId(Long patientId);
    Page<PatientResponse> findAllByDepartmentId(Long departmentId, int page, int size);
    Page<PatientResponse> findAllByCurrentDoctor(int page, int size);
    PatientDetailResponse findByIdAndDepartmentId(Long id, Long departmentId);
    Patient findByIdAndCurrentDoctor(Long id);

    void updatePatient(Long patientId, PatientProfileRequest request);
    void updatePatientInsuranceNumber(Long patientId, InsuranceNumberRequest  request);
}
