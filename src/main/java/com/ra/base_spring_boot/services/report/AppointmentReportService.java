package com.ra.base_spring_boot.services.report;

import com.ra.base_spring_boot.dto.resp.AppointmentReport;
import com.ra.base_spring_boot.model.Appointment;

import java.util.List;
import java.util.Map;

public interface AppointmentReportService {
    AppointmentReport getAppointmentReport();

    Long getTotalAppointments();

    Long getTodayAppointments();

    Long getAppointmentsThisMonth();

    Map<String, Long> getAppointmentsByStatus(List<Appointment> appointments);
}

