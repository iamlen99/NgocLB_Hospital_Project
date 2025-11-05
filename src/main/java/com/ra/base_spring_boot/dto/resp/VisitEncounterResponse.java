package com.ra.base_spring_boot.dto.resp;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class VisitEncounterResponse {
    private Long id;

    private Long medicalRecordId;

    private LocalDateTime visitDate;

    private String symptoms;

    private String diagnosis;

    private String treatmentPlan;

    private LocalDate followUpDate;
}
