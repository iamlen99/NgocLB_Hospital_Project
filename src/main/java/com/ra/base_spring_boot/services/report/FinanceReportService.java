package com.ra.base_spring_boot.services.report;

import com.ra.base_spring_boot.dto.resp.FinanceReport;
import com.ra.base_spring_boot.model.Invoice;
import com.ra.base_spring_boot.model.Payment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface FinanceReportService {
    FinanceReport getFinanceReport();

    BigDecimal getTotalRevenue();

    BigDecimal getCollected();

    BigDecimal getOutstanding();

    BigDecimal getInsuranceCovered();

    BigDecimal getPatientPayable();

    Map<String, Long> getInvoicesByStatus(List<Invoice> invoices);

    Map<String, BigDecimal> getPaymentsByMethod(List<Payment> payments);

    Map<String, BigDecimal> getRevenueByMonth(List<Invoice> invoices);
}


