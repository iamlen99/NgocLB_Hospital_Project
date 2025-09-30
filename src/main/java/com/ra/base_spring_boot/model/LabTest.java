package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "lab_test")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabTest extends BaseObject {
    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 50, nullable = false)
    private String category;

    @Column(name = "normal_range", length = 100, nullable = false)
    private String normalRange;

    @Column(length = 20, nullable = false)
    private String unit;

    @Column(columnDefinition = "DECIMAL(12,2) CHECK (price > 0)")
    private BigDecimal price;
}
