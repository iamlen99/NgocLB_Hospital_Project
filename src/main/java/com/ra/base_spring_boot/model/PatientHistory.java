package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "patient_history")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientHistory extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Column(name = "allergy")
    private String allergy;

    @Column(name = "chronic_disease")
    private String chronicDisease;

    @Column(name = "surgery_history")
    private String surgeryHistory;

    @Column(name = "family_history")
    private String familyHistory;

    @ManyToOne
    @JoinColumn(name = "created_by_id")
    private User createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by_id")
    private User updatedBy;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;
}
