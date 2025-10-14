package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.PrescriptionDetailResponse;
import com.ra.base_spring_boot.dto.resp.PrescriptionResponse;
import com.ra.base_spring_boot.model.Prescription;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long>
{
    @Query("""
        select new com.ra.base_spring_boot.dto.resp.PrescriptionResponse(
                pd.id,
                d.drugCode,
                d.name,
                pd.dosage,
                pd.frequency,
                pd.duration,
                p.note
        )
        from Prescription p
        join PrescriptionDetail pd on p = pd.prescription
        join Drug d on pd.drug = d
        join p.visitEncounter v
        join v.medicalRecord m
        where m.patient.id = :patientId
""")
    List<PrescriptionResponse> findAllByCurrentPatient(@Param("patientId") Long patientId);
}
