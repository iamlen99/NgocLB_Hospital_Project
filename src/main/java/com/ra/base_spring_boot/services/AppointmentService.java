package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.model.Appointment;
import org.springframework.data.domain.Page;

public interface AppointmentService {
    Appointment findById(Long id);

    Page<AppointmentResponse> getAllAppointmentsByDepartmentId(Long departmentId,int page, int size);

    Appointment addAppointment(Long departmentId, AppointmentRequest request);

    Appointment updateAppointment(Long id, Long departmentId, AppointmentRequest request);

    void deleteAppointment(Long id);

    Appointment assignAppointment(Long appointmentId);

    Appointment cancelAppointment(Long appointmentId);
}
