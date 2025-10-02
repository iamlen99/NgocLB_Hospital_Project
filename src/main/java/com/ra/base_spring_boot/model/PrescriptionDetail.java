package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "prescription_detail")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PrescriptionDetail extends BaseObject {

    @ManyToOne
    @JoinColumn(name = "prescriptions_id")
    private Prescriptions prescriptions;

    @ManyToOne
    @JoinColumn(name = "drug_id")
    private Drug drug;

    @Column(name = "dosage",length = 50)
    private String dosage;

    @Column(name = "frequency",length = 50)
    private String frequency;

    @Column(name = "duration",length = 50)
    private String duration;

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
