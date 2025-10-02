package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.repository.IDoctorRepository;
import com.ra.base_spring_boot.services.IDepartmentService;
import com.ra.base_spring_boot.services.IDoctorService;
import com.ra.base_spring_boot.services.IUserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DoctorServiceImpl implements IDoctorService {
    @Autowired
    private IDoctorRepository doctorRepository;
    @Autowired
    private IDepartmentService departmentService;
    @Autowired
    private IUserService userService;

    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Doctor with id " + id + " not found!"));
    }

    public Page<Doctor> findAll(int page, int size) {
        return doctorRepository.findAll(PageRequest.of(page, size));
    }

    public Doctor create(Doctor doctor) {
        doctor.setUser(userService.findById(doctor.getUser().getId()));
        doctor.setDepartment(departmentService.findById(doctor.getDepartment().getId()));
        doctor.setCreatedBy(userService.getAuthenticatedUser().getUser());
        doctor.setCreatedDate(LocalDateTime.now());
        return doctorRepository.save(doctor);
    }

    public Doctor update(Doctor doctor) {
        Doctor doctorUpdate = findById(doctor.getId());
        doctorUpdate.setDepartment(doctor.getDepartment());
        doctorUpdate.setUser(userService.findById(doctor.getUser().getId()));
        doctorUpdate.setSpecialization(doctor.getSpecialization());
        doctorUpdate.setLicenseNumber(doctor.getLicenseNumber());
        doctorUpdate.setUpdatedBy(userService.getAuthenticatedUser().getUser());
        doctorUpdate.setUpdatedDate(LocalDateTime.now());
        return doctorRepository.save(doctorUpdate);
    }

    public void delete(Long id) {
        if (doctorRepository.findById(id).isPresent()) {
            doctorRepository.deleteById(id);
        }
    }

}
