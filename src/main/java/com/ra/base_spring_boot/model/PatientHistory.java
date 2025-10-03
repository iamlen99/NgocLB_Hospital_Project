package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "patient_history")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientHistory extends BaseObject
{
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    private String allergy;

    @Column(name = "chronic_disease")
    private String chronicDisease;

    @Column(name = "surgery_history")
    private String surgeryHistory;

    @Column(name = "family_history")
    private String familyHistory;
}
