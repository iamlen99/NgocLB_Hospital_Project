package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.PrescriptionDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionDetailRepository extends JpaRepository<PrescriptionDetail, Long> {
    Page<PrescriptionDetail> findByPrescription_Id(Pageable pageable, Long id);
}
