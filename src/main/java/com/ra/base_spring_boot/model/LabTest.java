package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "lab_test")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LabTest extends BaseObject {

    @Column(name = "name", nullable = false,length = 100)
    @NotBlank(message = "Can't blank Lab test name")
    private String name;

    @Column(name = "category", nullable = false,length = 50)
    @NotBlank(message = "Can't blank category")
    private String category;

    @Column(name = "normal_range", nullable = false,length = 100)
    @NotBlank(message = "Can't blank normal range")
    private String normalRange;

    @Column(name = "unit", nullable = false,length = 20)
    @NotBlank(message = "Can't blank unit")
    private String unit;

    @Column(name = "price")
    @Min(0)
    private BigDecimal price;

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
