package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.VitalSignResponse;
import com.ra.base_spring_boot.model.VitalSign;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VitalSignRepository extends JpaRepository<VitalSign,Long> {
    Page<VitalSign> findVitalSignsByPatient_IdAndDepartment_Id(Pageable pageable, Long departmentId, Long patientId);
}
