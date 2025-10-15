package com.ra.base_spring_boot.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InvoiceResponse {
    private Long id;

    private String invoicePatientName;

    private LocalDateTime visitEncounterDate;

    private BigDecimal totalAmount;

    private String invoiceStatus;
}
