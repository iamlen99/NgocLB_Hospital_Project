package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.RecordResponse;
import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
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
                    m.id,
                    m.patient.fullName,
                    up.fullName,
                    m.department.name,
                    m.text,
                    m.status
                )
                FROM MedicalRecord m
                JOIN m.doctor d
                JOIN d.user u
                JOIN UserProfile up on up.user = u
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

    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.RecordResponse(
                    m.id,
                    m.patient.fullName,
                    up.fullName,
                    m.department.name,
                    m.text,
                    m.status
                )
                FROM MedicalRecord m
                JOIN m.doctor d
                JOIN d.user u
                JOIN UserProfile up on up.user = u
                WHERE m.doctor.id = :doctorId
            """)
    Page<RecordResponse> findAllMedicalRecordsByDoctorId(@Param("doctorId") Long doctorId, Pageable pageable);

    @Query("""
                SELECT m
                FROM MedicalRecord m
                WHERE m.id = :id
                AND m.doctor.id = :doctorId
            """)
    Optional<MedicalRecord> findByIdAndCurrentDoctorId(@Param("id") Long id, @Param("doctorId") Long doctorId);

    boolean findByPatientId(Long patientId);

    Optional<MedicalRecord> findByPatientIdAndStatus(Long patientId, MedicalRecordStatus status);

    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.RecordResponse(
                   m.id,
                   m.patient.fullName,
                   up.fullName,
                   m.department.name,
                   m.text)
                FROM MedicalRecord m
                join m.doctor d
                join d.user u
                join u.profile up
                WHERE m.id = :id
                AND m.doctor.id = :doctorId
            """)
    Page<RecordResponse> findAllByPatientId(Long patientId, Pageable pageable);
}
