package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.model.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    @Query("""
                SELECT new com.ra.base_spring_boot.dto.resp.AppointmentResponse(
                    u.fullName,
                    a.patient.fullName,
                    a.appointmentDate,
                    a.note
                )
                FROM Appointment a
                JOIN UserProfile u ON u.user.id = a.doctor.user.id
                WHERE a.doctor.department.id = :departmentId
            """)
    Page<AppointmentResponse> findAllAppointments(Long departmentId, Pageable pageable);

    Long countByAppointmentDateBetween(LocalDateTime start, LocalDateTime end);
}
