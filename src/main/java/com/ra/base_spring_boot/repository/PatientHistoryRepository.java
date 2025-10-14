package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.PatientHistoryResponse;
import com.ra.base_spring_boot.model.PatientHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PatientHistoryRepository extends JpaRepository<PatientHistory, Long>
{
    @Query("""
                select new com.ra.base_spring_boot.dto.resp.PatientHistoryResponse(
                p.patient.fullName,
                p.allergy,
                p.chronicDisease,
                p.surgeryHistory,
                p.familyHistory
                )
                from PatientHistory p
                where p.patient.id = :patientId
            """)
    Optional<PatientHistoryResponse> findByCurrentPatient(@Param("patientId") Long patientId);
}
