package com.ra.base_spring_boot.services.impl.reportImpl;

import com.ra.base_spring_boot.dto.resp.AppointmentReport;
import com.ra.base_spring_boot.model.Appointment;
import com.ra.base_spring_boot.repository.AppointmentRepository;
import com.ra.base_spring_boot.services.report.AppointmentReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentReportServiceImpl implements AppointmentReportService {
    private final AppointmentRepository appointmentRepository;

    @Override
    public AppointmentReport getAppointmentReport() {
        List<Appointment> appointments = appointmentRepository.findAll();
        return AppointmentReport.builder()
                .totalAppointments(getTotalAppointments())
                .todayAppointments(getTodayAppointments())
                .appointmentsThisMonth(getAppointmentsThisMonth())
                .byStatus(getAppointmentsByStatus(appointments))
                .build();
    }

    @Override
    public Long getTotalAppointments() {
        return appointmentRepository.count();
    }

    @Override
    public Long getTodayAppointments() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.plusDays(1).atStartOfDay().minusNanos(1);
        return appointmentRepository.countByAppointmentDateBetween(startOfDay, endOfDay);
    }

    @Override
    public Long getAppointmentsThisMonth() {
        LocalDate now = LocalDate.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = now.plusMonths(1).withDayOfMonth(1).atStartOfDay().minusNanos(1);
        return appointmentRepository.countByAppointmentDateBetween(startOfMonth, endOfMonth);
    }

    @Override
    public Map<String, Long> getAppointmentsByStatus(List<Appointment> appointments) {
        return appointments.stream()
                .collect(Collectors.groupingBy(
                        appt -> appt.getStatus().name(),
                        Collectors.counting()
                ));
    }
}
