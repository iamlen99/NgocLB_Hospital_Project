package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AppointmentReport {
    private Long totalAppointments;

    private Long todayAppointments;

    private Long appointmentsThisMonth;

    private Map<String, Long> byStatus;
}


