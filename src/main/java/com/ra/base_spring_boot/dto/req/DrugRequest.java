package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class DrugRequest
{
    @NotBlank(message = "Drug code can not be blank")
    private String drugCode;

    @NotBlank(message = "Drug name can not be blank")
    private String name;

    private String type;

    private String unit;

    @Min(value = 0, message = "Stock quantity must be greater than or equal to 0")
    private int stockQuantity;

    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    private String manufacturer;

    @FutureOrPresent(message = "Expiry date must be present or future")
    private LocalDate expiryDate;
}
