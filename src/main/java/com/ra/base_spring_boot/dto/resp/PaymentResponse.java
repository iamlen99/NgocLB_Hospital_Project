package com.ra.base_spring_boot.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PaymentResponse {
    private Long id;

    private String patientName;

    private BigDecimal amount;

    private String paymentMethod;

    private String invoiceStatus;

    private LocalDate paymentDate;
}
