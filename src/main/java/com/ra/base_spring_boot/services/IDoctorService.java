package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.model.Doctor;
import org.springframework.data.domain.Page;

public interface IDoctorService {
    Doctor findById(Long id);
    Page<DoctorResponse> findAll(int page, int size);
    Doctor create(DoctorRequest doctorRequest);
    Doctor update(DoctorRequest doctorRequest, Long id);
    void delete(Long id);
}
