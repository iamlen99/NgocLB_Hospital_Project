package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import java.math.BigDecimal;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class FinanceReport {
    // Tổng doanh thu (tổng invoice.totalAmount)
    private BigDecimal totalRevenue;

    // Tổng tiền đã thu (tổng payment.amount)
    private BigDecimal collected;

    // Tổng công nợ còn lại (tổng invoice chưa trả đủ)
    private BigDecimal outstanding;

    // Doanh thu do bảo hiểm chi trả
    private BigDecimal insuranceCovered;

    // Doanh thu bệnh nhân tự chi trả
    private BigDecimal patientPayable;

    // Thống kê số lượng hóa đơn theo trạng thái (PAID, PARTIAL, UNPAID)
    private Map<String, Long> byInvoiceStatus;

    // Thống kê doanh thu theo phương thức thanh toán (CASH, BANK_TRANSFER, CREDIT_CARD…)
    private Map<String, BigDecimal> byPaymentMethod;

    // Doanh thu theo tháng (yyyy-MM → amount)
    private Map<String, BigDecimal> byMonth;
}





