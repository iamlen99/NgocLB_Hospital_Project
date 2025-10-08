package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class VisitEncounterRequest extends BaseObject {
    private LocalDateTime visitDate;

    private String symptoms;

    private String diagnosis;

    private String treatmentPlan;

    @FutureOrPresent(message = "The follow up date must be present or future")
    private LocalDate followUpDate;
}
