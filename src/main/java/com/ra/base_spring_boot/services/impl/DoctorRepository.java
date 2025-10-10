package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.model.Doctor;
import org.springframework.data.repository.Repository;

interface DoctorRepository extends Repository<Doctor, Long> {
}
