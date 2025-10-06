package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.WorkSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface IWorkScheduleRepository extends JpaRepository<WorkSchedule,Long> {
    void deleteByDoctorAndDateBetween(Doctor doctor, LocalDate startDate, LocalDate endDate);
}
