package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.model.Doctor;
import org.springframework.data.domain.Page;

public interface IDoctorService {
    Doctor findById(Long id);
    Page<Doctor> findAll(int page, int size);
    Doctor create(Doctor doctor);
    Doctor update(Doctor doctor);
    void delete(Long id);
}
