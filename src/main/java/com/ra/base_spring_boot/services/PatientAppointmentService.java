package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.model.Appointment;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface PatientAppointmentService {
    Page<DoctorResponse> getDoctorList(int page, int size);

    DoctorRequest getDoctorByDoctorId(Long id);

    Appointment createAppointment(AppointmentRequest appointmentRequest);

    Page<AppointmentResponse> getMineAppointmentList(int page, int size);

    Appointment cancelAppointment(Long id);

    Appointment rescheduleAppointment(Long id, LocalDateTime newAppointmentDate);
}
