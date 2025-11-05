package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    Page<Doctor> findDoctorsByDepartment_Id(Pageable pageable, Long departmentId);

    boolean existsByUser_Id(Long id);

    Doctor findDoctorByLicenseNumber(String licenseNumber);

    Optional<Doctor> findByUserId(Long userId);
}
