package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.TransitionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_log")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class InventoryLog extends BaseObject {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_id")
    private Drug drug;

    @Enumerated(EnumType.STRING)
    @JoinColumn(name = "transition_type", nullable = false)
    private TransitionType transitionType;

    @Column(columnDefinition = "INT CHECK (quantity >= 0)")
    private int quantity;

    @Column(name = "transition_date")
    private LocalDateTime transitionDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
