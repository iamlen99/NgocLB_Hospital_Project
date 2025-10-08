package com.ra.base_spring_boot.services.impl.reportImpl;

import com.ra.base_spring_boot.dto.resp.FinanceReport;
import com.ra.base_spring_boot.model.Invoice;
import com.ra.base_spring_boot.model.Payment;
import com.ra.base_spring_boot.repository.InvoiceRepository;
import com.ra.base_spring_boot.repository.PaymentRepository;
import com.ra.base_spring_boot.services.report.FinanceReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FinanceReportServiceImpl implements FinanceReportService {

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public FinanceReport getFinanceReport() {
        List<Invoice> invoices = invoiceRepository.findAll();
        List<Payment> payments = paymentRepository.findAll();

        return FinanceReport.builder()
                .totalRevenue(getTotalRevenue())
                .collected(getCollected())
                .outstanding(getOutstanding())
                .insuranceCovered(getInsuranceCovered())
                .patientPayable(getPatientPayable())
                .byInvoiceStatus(getInvoicesByStatus(invoices))
                .byPaymentMethod(getPaymentsByMethod(payments))
                .byMonth(getRevenueByMonth(invoices))
                .build();
    }

    @Override
    public BigDecimal getTotalRevenue() {
        return invoiceRepository.findAll().stream()
                .map(Invoice::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal getCollected() {
        return paymentRepository.findAll().stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal getOutstanding() {
        return getTotalRevenue().subtract(getCollected());
    }

    @Override
    public BigDecimal getInsuranceCovered() {
        return invoiceRepository.findAll().stream()
                .map(Invoice::getInsuranceCovered)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal getPatientPayable() {
        return invoiceRepository.findAll().stream()
                .map(Invoice::getPatientPayable)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public Map<String, Long> getInvoicesByStatus(List<Invoice> invoices) {
        return invoices.stream()
                .collect(Collectors.groupingBy(
                        inv -> inv.getStatus().name(),
                        Collectors.counting()
                ));
    }

    @Override
    public Map<String, BigDecimal> getPaymentsByMethod(List<Payment> payments) {
        return payments.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getMethod().name(),
                        Collectors.mapping(Payment::getAmount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
                ));
    }

    @Override
    public Map<String, BigDecimal> getRevenueByMonth(List<Invoice> invoices) {
        return invoices.stream()
                .collect(Collectors.groupingBy(
                        inv -> inv.getCreatedDate().getYear() + "-" +
                                String.format("%02d", inv.getCreatedDate().getMonthValue()),
                        Collectors.mapping(Invoice::getTotalAmount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
                ));
    }
}
