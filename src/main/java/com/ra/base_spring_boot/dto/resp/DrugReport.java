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

        public DrugReport(Number totalDrugs,
                          Number totalStockQuantity,
                          Number totalInventoryValue,
                          Number averageDrugPrice,
                          Number manufacturerCount) {
                this.totalDrugs = totalDrugs.longValue();
                this.totalStockQuantity = totalStockQuantity.longValue();
                this.totalInventoryValue = BigDecimal.valueOf(totalInventoryValue.doubleValue());
                this.averageDrugPrice = BigDecimal.valueOf(averageDrugPrice.doubleValue());
                this.manufacturerCount = manufacturerCount.longValue();
        }
}


