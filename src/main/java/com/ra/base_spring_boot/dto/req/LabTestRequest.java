package com.ra.base_spring_boot.dto.req;

import jakarta.persistence.Column;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabTestRequest {
    @NotBlank(message = "Lab test name cannot be null")
    private String name;

    @NotBlank(message = "Category cannot be null")
    private String category;

    @NotBlank(message = "Normal range cannot be null")
    private String normalRange;

    @NotBlank(message = "Unit cannot be null")
    private String unit;

    @DecimalMin(value = "0.01", message = "Price must greater than 0")
    private BigDecimal price;
}
