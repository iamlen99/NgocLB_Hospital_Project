package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.LabResultResponse;
import com.ra.base_spring_boot.model.LabResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabResultRepository extends JpaRepository<LabResult, Long> {
    @Query("""
        select new com.ra.base_spring_boot.dto.resp.LabResultResponse(
            l.id,
            lr.id,
            l.resultValue,
            l.resultFile,
            l.note
        )
        from LabResult l
        join l.labRequest lr
        join lr.visitEncounter v
        join v.medicalRecord m
        where m.patient.id = :patientId
""")
    List<LabResultResponse> findAllByCurrentPatient(@Param("patientId") Long patientId);
}
