package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.RecordResponse;
import com.ra.base_spring_boot.model.MedicalRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IMedicalRecordRepository extends JpaRepository<MedicalRecord,Long> {
    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.RecordResponse(
                    m.patient.fullName,
                    u.fullName,
                    m.department.name,
                    m.text,
                    m.status
                )
                FROM MedicalRecord m
                JOIN UserProfile u ON u.user.id = m.doctor.user.id
                WHERE m.department.id = :departmentId
            """)
    Page<RecordResponse> findAllMedicalRecordsByDepartmentId(@Param("departmentId") Long departmentId, Pageable pageable);

    @Query("""
                SELECT m
                FROM MedicalRecord m
                WHERE m.id = :id
                AND m.department.id = :departmentId
            """)
    Optional<MedicalRecord> findByIdAndDepartmentId(@Param("id") Long id, @Param("departmentId") Long departmentId);
}
