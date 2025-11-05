package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentDetailResponse;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.model.Appointment;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import org.springframework.data.domain.Page;

public interface AppointmentService {
    Appointment findById(Long id);

    AppointmentDetailResponse findAppointmentById(Long id);

    Page<AppointmentResponse> getAllAppointmentsByDepartmentId(Long departmentId,int page, int size);

    Page<AppointmentResponse> getAllAppointmentsByCurrentDoctor(int page, int size);

    AppointmentDetailResponse getAppointmentByIdAndCurrentDoctor(Long appointmentId);

    AppointmentDetailResponse addAppointment(Long departmentId, AppointmentRequest request);

    void updateAppointment(Long id, Long departmentId, AppointmentRequest request);

    void deleteAppointment(Long id);

    void assignAppointment(Long appointmentId);

    void cancelAppointment(Long appointmentId);

    void changeAppointmentStatus(Long appointmentId, String status);

}
