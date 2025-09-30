package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "visit_encounter")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class VisitEncounter extends BaseObject {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "record_id")
    private MedicalRecord medicalRecord;

    private LocalDateTime visitDate;

    private String symptoms;

    private String diagnosis;

    @Column(name = "treatment_plan")
    private String treatmentPlan;

    @Column(name = "follow_up_date")
    private LocalDate followUpDate;
}
