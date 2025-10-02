package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "drug")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Drug extends BaseObject {
    @Column(name = "drug_code", nullable = false, length = 50)
    @NotBlank(message = "Can't Blank Drug Code")
    private String drugCode;

    @Column(name = "name",nullable = false,length = 200)
    @NotBlank(message = "Can't blank Drug name")
    private String name;

    @Column(name = "type",length = 50)
    private String type;

    @Column(name = "unit",length = 50)
    private String unit;

    @Column(name = "stock_quantity")
    @Min(0)
    private Integer stockQuantity;

    @Column(name = "price")
    @Min(0)
    private BigDecimal price;

    @Column(name = "manufacturer",length = 200)
    private String manufacturer;

    @Column(name = "expiry_date")
    @FutureOrPresent(message = "Start date cannot be before today")
    private LocalDateTime expiryDate;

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
