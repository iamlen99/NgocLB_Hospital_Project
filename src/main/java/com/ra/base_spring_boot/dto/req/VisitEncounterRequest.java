package com.ra.base_spring_boot.dto.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class VisitEncounterRequest {
    private Long id;

    private Long MedicalRecordId;

    private LocalDateTime visitDate;

    private String symptoms;

    private String diagnosis;

    private String treatmentPlan;

    private LocalDate followUpDate;
}
