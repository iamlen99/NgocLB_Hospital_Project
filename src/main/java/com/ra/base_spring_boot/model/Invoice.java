package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.InvoiceStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "invoices")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Invoice extends BaseObject {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id")
    private VisitEncounter visitEncounter;

    @Column(name = "total_amount", columnDefinition = "DECIMAL(12,2) CHECK (total_amount >= 0)")
    private BigDecimal totalAmount;

    @Column(name = "insurance_covered", columnDefinition = "DECIMAL(12,2) CHECK (insurance_covered >= 0)")
    private BigDecimal insuranceCovered;

    @Column(name = "patient_payable", columnDefinition = "DECIMAL(12,2) CHECK (patient_payable >= 0)")
    private BigDecimal patientPayable;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvoiceStatus status;

    @OneToMany(mappedBy = "invoice", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> payment;
}
