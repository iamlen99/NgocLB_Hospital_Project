package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "doctorEvaluations")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DoctorEvaluation extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "doctor_user_id")
    private Doctor doctor;
    private int workQuality;
    private int punctuality;
    private int attitude;
    private String comment;
}
