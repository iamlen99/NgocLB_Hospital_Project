package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.MedicationOrderResponse;
import com.ra.base_spring_boot.model.MedicationOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Range;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicationOrderRepository extends JpaRepository<MedicationOrder, Long> {
    Page<MedicationOrder> findMedicationOrdersByDepartment_IdAndPatient_Id(Pageable pageable, Long departmentId, Long patientId);

    Page<MedicationOrder> findMedicationOrdersByDepartment_Id(Pageable pageable, Long departmentId);
}
