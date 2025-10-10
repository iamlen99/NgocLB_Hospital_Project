package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.SideEffectSeverity;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "side_effect_report")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SideEffectReport extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "medication_order_id")
    private MedicationOrder medicationOrder;

    @ManyToOne
    @JoinColumn(name = "care_note_id")
    private CareNote careNote;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    private SideEffectSeverity severity;

    private String actionTaken;
}
