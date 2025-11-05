package com.ra.base_spring_boot.dto.resp;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DrugResponse
{
    private Long id;

    private String name;

    private String type;

    private int stockQuantity;

    private BigDecimal price;

    private String manufacturer;

    private LocalDate expiryDate;
}
