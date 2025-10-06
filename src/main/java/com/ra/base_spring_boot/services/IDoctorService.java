package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.model.Doctor;
import org.springframework.data.domain.Page;

public interface IDoctorService {
    Doctor findById(Long id);
    Page<DoctorRequest> findAll(int page, int size);
    Doctor create(DoctorRequest doctorRequest, Long roleId);
    Doctor update(DoctorRequest doctorRequest, Long id, Long roleId);
    void delete(Long id);
}
