package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.resp.AppointmentDetailResponse;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.model.Appointment;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {
    public AppointmentDetailResponse toDetailResponse(Appointment appointment) {
        return AppointmentDetailResponse.builder()
                .id(appointment.getId())
                .doctorName(appointment.getDoctor().getUser().getProfile().getFullName())
                .patientName(appointment.getPatient().getFullName())
                .appointmentDate(appointment.getAppointmentDate())
                .note(appointment.getNote())
                .appointmentStatus(appointment.getStatus())
                .createdBy(appointment.getCreatedBy() != null ? appointment.getCreatedBy().getUsername() : null)
                .createdDate(appointment.getCreatedDate())
                .updatedBy(appointment.getUpdatedBy() != null ? appointment.getUpdatedBy().getUsername() : null)
                .updatedDate(appointment.getUpdatedDate())
                .build();
    }

    public AppointmentResponse toResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .doctorName(appointment.getDoctor().getUser().getProfile().getFullName())
                .patientName(appointment.getPatient().getFullName())
                .appointmentDate(appointment.getAppointmentDate())
                .note(appointment.getNote())
                .build();
    }
}
