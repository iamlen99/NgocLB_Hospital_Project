package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.MedicationOrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "medical_orders")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MedicationOrder extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "patient_user_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_user_id")
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "nurse_user_id")
    private Doctor nurse;

    @OneToMany(mappedBy = "medical_order_id", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Drug> drugList;

    @Enumerated(EnumType.STRING)
    private MedicationOrderStatus status;

}
