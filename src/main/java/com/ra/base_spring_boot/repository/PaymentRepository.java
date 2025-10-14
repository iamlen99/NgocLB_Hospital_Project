package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface PaymentRepository extends JpaRepository<Payment, Long>
{
    interface DoctorRepository extends Repository<Doctor, Long> {
    }
}
