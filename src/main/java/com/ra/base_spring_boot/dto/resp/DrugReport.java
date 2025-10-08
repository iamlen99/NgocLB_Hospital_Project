package com.ra.base_spring_boot.dto.resp;

import lombok.*;

import java.math.BigDecimal;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DrugReport {
    private Long totalDrugs;

    private Long totalStockQuantity;

    private BigDecimal totalInventoryValue;

    private BigDecimal averageDrugPrice;

    private Long manufacturerCount;
}


