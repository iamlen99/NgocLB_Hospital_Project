package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.InvoiceDetailsResponse;
import com.ra.base_spring_boot.dto.req.PaymentRequest;
import com.ra.base_spring_boot.dto.resp.InvoiceResponse;
import com.ra.base_spring_boot.dto.resp.PaymentResponse;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Invoice;
import com.ra.base_spring_boot.model.Payment;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.InvoiceRepository;
import com.ra.base_spring_boot.repository.PaymentRepository;
import com.ra.base_spring_boot.services.IUserService;

import com.ra.base_spring_boot.services.PatientInvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientInvoiceServiceImpl implements PatientInvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final IUserService userService;
    private final PaymentRepository paymentRepository;

    public Page<InvoiceResponse> findAllByPatientId(int page, int size) {
        User currentUser = userService.getAuthenticatedUser().getUser();
        return invoiceRepository.findInvoicesByPatient_Id(PageRequest.of(page, size), currentUser.getId())
                .map(invoice -> new InvoiceResponse(
                        invoice.getId(),
                        invoice.getPatient().getFullName(),
                        invoice.getVisitEncounter().getVisitDate(),
                        invoice.getTotalAmount(),
                        invoice.getStatus().toString()
                ));
    }

    public InvoiceDetailsResponse findInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id).orElseThrow(() -> new HttpNotFound("Invoice not found with id: " + id));
        return InvoiceDetailsResponse.builder()
                .id(invoice.getId())
                .invoiceVisitEncounterMedicalRecordId(invoice.getVisitEncounter().getId())
                .invoiceVisitEncounterMedicalRecordSymptoms(invoice.getVisitEncounter().getSymptoms())
                .invoiceVisitEncounterMedicalRecordDiagnosis(invoice.getVisitEncounter().getDiagnosis())
                .invoiceVisitEncounterMedicalRecordFollowUpDate(invoice.getVisitEncounter().getFollowUpDate())
                .invoicePatientName(invoice.getPatient().getFullName())
                .totalAmount(invoice.getTotalAmount())
                .insuranceCovered(invoice.getInsuranceCovered())
                .patientPayable(invoice.getPatientPayable())
                .invoiceStatus(invoice.getStatus().toString())
                .build();

    }

    public Payment createPayment(PaymentRequest paymentRequest, Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId).orElseThrow(() -> new HttpNotFound("Invoice not found with id: " + paymentRequest.getInvoiceId()));
        Payment payment = Payment.builder()
                .invoice(invoice)
                .method(paymentRequest.getMethod())
                .amount(paymentRequest.getAmount())
                .build();
        return paymentRepository.save(payment);
    }

    public Page<PaymentResponse> findAllByInvoiceId(Long invoiceId, int page, int size) {
        return paymentRepository.findPaymentsByInvoice_Id(PageRequest.of(page, size), invoiceId)
                .map(
                        payment -> new PaymentResponse(
                                payment.getId(),
                                payment.getInvoice().getPatient().getFullName(),
                                payment.getAmount(),
                                payment.getMethod().toString(),
                                payment.getInvoice().getStatus().toString(),
                                payment.getPaidDate().toLocalDate()
                        )
                );
    }
}
