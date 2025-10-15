package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.constants.PaymentMethod;
import com.ra.base_spring_boot.services.IPrescriptionService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
public class PaymentRequest {
    private Long id;

    @NotNull(message = "Can't default invoice id")
    private Long invoiceId;

    @Pattern(regexp = "PENDING|GIVEN|SKIPPED|REPORTED", message = "the method only get : CASH, CREDIT_CARD, BANK_TRANSFER, E_WALLET ")
    private PaymentMethod method;

    @NotNull(message = "Can't default amount")
    private BigDecimal amount;
}
