package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.model.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
//    @Query("""
//                SELECT new com.ra.base_spring_boot.dto.resp.AppointmentResponse(
//                    a.id,
//                    up.fullName,
//                    a.patient.fullName,
//                    a.appointmentDate,
//                    a.note
//                )
//                FROM Appointment a
//                JOIN a.doctor d
//                    JOIN d.user u
//                    JOIN UserProfile up ON up.user = u
//                WHERE a.doctor.department.id = :departmentId
//            """)
//    Page<AppointmentResponse> findAllAppointments(@Param("departmentId") Long departmentId, Pageable pageable);

    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.AppointmentResponse(
                    a.id,
                    up.fullName,
                    a.patient.fullName,
                    a.appointmentDate,
                    a.note
                )
                FROM Appointment a
                JOIN a.doctor d
                    JOIN d.user u
                    JOIN UserProfile up ON up.user = u
                WHERE a.doctor.id = :doctorId
            """)
    Page<AppointmentResponse> findAllAppointmentsByCurrentDoctor(@Param("doctorId") Long doctorId, Pageable pageable);

    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.AppointmentResponse(
                    a.id,
                    up.fullName,
                    a.patient.fullName,
                    a.appointmentDate,
                    a.note
                )
                FROM Appointment a
                JOIN a.doctor d
                    JOIN d.user u
                    JOIN UserProfile up ON up.user = u
                WHERE a.id = :id
                AND a.doctor.id = :doctorId
            """)
    AppointmentResponse findAppointmentByIdAndCurrentDoctor(@Param("id") Long id, @Param("doctorId") Long doctorId);

    Long countByAppointmentDateBetween(LocalDateTime start, LocalDateTime end);

    Page<Appointment> findAppointmentsByPatient_Id(Pageable pageable, Long id);

    Appointment findByIdAndDoctor_Id(Long id, Long doctorId);
}
