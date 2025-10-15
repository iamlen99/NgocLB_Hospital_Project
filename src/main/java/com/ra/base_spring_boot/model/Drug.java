package com.ra.base_spring_boot.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "drugs")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Drug extends BaseObject
{
    @Column(name = "drug_code", nullable = false, length = 50, unique = true)
    private String drugCode;

    @Column(length = 200, nullable = false)
    private String name;

    @Column(length = 50)
    private String type;

    @Column(length = 50)
    private String unit;

    @Column(name = "stock_quantity", columnDefinition = "INT CHECK (stock_quantity >= 0)")
    private int stockQuantity;

    @Column(columnDefinition = "DECIMAL(12,2) DOUBLE CHECK (price > 0)")
    private BigDecimal price;

    @Column(length = 200)
    private String manufacturer;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medication_order_id")
    @JsonIgnore
    private MedicationOrder medicationOrder;
}
