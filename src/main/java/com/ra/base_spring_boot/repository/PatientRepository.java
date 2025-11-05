package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.PatientProfile;
import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long>
{
    @Query(""" 
            SELECT COUNT(p) FROM Patient p
            WHERE MONTH(p.createdDate) = MONTH(CURRENT_DATE)
            AND YEAR(p.createdDate) = YEAR(CURRENT_DATE)
            """)
    Long countPatientsThisMonth();

    @Query(
            value = """
        SELECT DISTINCT new com.ra.base_spring_boot.dto.resp.PatientResponse(
            p.id,
            p.patientCode,
            p.fullName,
            p.dateOfBirth,
            CASE WHEN p.gender = TRUE THEN 'Male' ELSE 'Female' END,
            p.address,
            p.phone
        )
        FROM Appointment a
        JOIN a.patient p
        WHERE a.doctor.department.id = :departmentId
        AND a.status = :status
    """,
            countQuery = """
        SELECT COUNT(DISTINCT p.id)
        FROM Patient p
        JOIN Appointment a ON a.patient = p
        WHERE a.doctor.department.id = :departmentId
        AND a.status = :status
    """
    )
    Page<PatientResponse> findAllPatientsByDepartmentId(
            @Param("departmentId") Long departmentId,
            @Param("status") com.ra.base_spring_boot.model.constants.AppointmentStatus status,
            Pageable pageable
    );

    @Query(value = """
    SELECT p
    FROM Appointment a
    JOIN a.patient p
    WHERE a.doctor.department.id = :departmentId
    AND a.status = :status
    """,
            countQuery = """
    SELECT COUNT(p)
    FROM Appointment a
    JOIN a.patient p
    WHERE a.doctor.department.id = :departmentId
    AND a.status = :status
    """
    )
    Page<Patient> findPatientsByDepartmentId(
            @Param("departmentId") Long departmentId,
            @Param("status") com.ra.base_spring_boot.model.constants.AppointmentStatus status,
            Pageable pageable
    );


    @Query("""
                SELECT DISTINCT p
                FROM Patient p
                JOIN Appointment a ON p.id = a.patient.id
                WHERE p.id =:id
                    AND a.doctor.department.id = :departmentId
                    AND a.status = com.ra.base_spring_boot.model.constants.AppointmentStatus.CONFIRMED
            """)
    Optional<Patient> findPatientByIdAndDepartmentId(@Param("id") Long id, @Param("departmentId") Long departmentId);

    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.PatientResponse(
                    p.id,
                    p.patientCode,
                    p.fullName,
                    p.dateOfBirth,
                    CASE WHEN p.gender = TRUE THEN 'Male' ELSE 'Female' END,
                    p.address,
                    p.phone
                )
                FROM Patient p
                JOIN Appointment a ON p = a.patient
                WHERE a.doctor.id = :doctorId
                AND a.status = com.ra.base_spring_boot.model.constants.AppointmentStatus.CONFIRMED
            """)
    Page<PatientResponse> findAllPatientsByCurrentDoctor(@Param("doctorId") Long doctorId, Pageable pageable);

    @Query("""
                SELECT DISTINCT p
                FROM Patient p
                JOIN Appointment a ON p = a.patient
                WHERE p.id =:id
                    AND a.doctor.id = :doctorId
                    AND a.status = com.ra.base_spring_boot.model.constants.AppointmentStatus.CONFIRMED
            """)
    Optional<Patient> findPatientByIdAndCurrentDoctorId(@Param("id") Long id, @Param("doctorId") Long doctorId);


    @Query("""
                SELECT
                p.patientCode,
                p.fullName,
                p.dateOfBirth,
                p.gender,
                p.address,
                p.phone,
                up.avatarUrl,
                p.insuranceNumber,
                p.emergencyContact
                FROM Patient p
                JOIN p.user u
                JOIN u.profile up
                where p.id = :patientId
            """)
    Optional<Patient> findPatientById(@Param("patientId") Long patientId);

    boolean existsByInsuranceNumber(String insuranceNumber);

    Patient findPatientByUser_id(Long id);
}
