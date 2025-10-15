package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Alert;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    Page<Alert> findAlertsByNurse_Department_IdAndPatient_Id(Pageable pageable, Long departmentId, Long patientId);
}
