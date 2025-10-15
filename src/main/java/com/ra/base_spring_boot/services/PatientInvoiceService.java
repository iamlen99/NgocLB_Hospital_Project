package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.PaymentRequest;
import com.ra.base_spring_boot.dto.resp.InvoiceDetailsResponse;
import com.ra.base_spring_boot.dto.resp.InvoiceResponse;
import com.ra.base_spring_boot.dto.resp.PaymentResponse;
import com.ra.base_spring_boot.model.Payment;
import org.springframework.data.domain.Page;

public interface PatientInvoiceService {
    Page<InvoiceResponse> findAllByPatientId(int page, int size);

    InvoiceDetailsResponse findInvoiceById(Long id);

    Payment createPayment(PaymentRequest paymentRequest, Long invoiceId);

    Page<PaymentResponse> findAllByInvoiceId(Long invoiceId, int page, int size);
}
