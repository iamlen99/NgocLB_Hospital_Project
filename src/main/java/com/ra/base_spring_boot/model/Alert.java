package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.SideEffectSeverity;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "alerts")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Alert extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "patient_user_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "nurse_user_id")
    private Doctor nurse;

    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private SideEffectSeverity severity;
}
