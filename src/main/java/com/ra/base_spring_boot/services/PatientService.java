package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.model.Patient;
import org.springframework.data.domain.Page;

public interface PatientService {
    Patient findById(Long id);
    Page<PatientResponse> findAllByDepartmentId(Long departmentId, int page, int size);
    Page<PatientResponse> findAllByCurrentDoctor(int page, int size);
    Patient findByIdAndDepartmentId(Long id, Long departmentId);
    Patient findByIdAndCurrentDoctor(Long id);

//    Patient create(PatientRequest request, Long roleId);
//    Patient update(PatientRequest request, Long id, Long roleId);
//    void delete(Long id);
}
