package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long>
{
}
