package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.Method;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Payment extends BaseObject {

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

    @Column(name = "method",nullable = false)
    @Enumerated(EnumType.STRING)
    private Method method;

    @Column(name = "amount")
    @Min(0)
    private BigDecimal amount;

    @Column(name = "paid_date")
    private LocalDateTime paidDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
