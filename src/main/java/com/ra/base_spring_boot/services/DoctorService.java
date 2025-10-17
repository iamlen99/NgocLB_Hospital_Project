package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.DoctorCreateRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.model.Doctor;
import org.springframework.data.domain.Page;

public interface DoctorService {
    Doctor findById(Long id);
    Page<DoctorResponse> findAll(int page, int size);
    DoctorRequest create(DoctorCreateRequest doctorCreateRequest);
    DoctorRequest update(DoctorCreateRequest doctorCreateRequest, Long id);
    void delete(Long id);
    DoctorRequest findDoctorById(Long id);
}
