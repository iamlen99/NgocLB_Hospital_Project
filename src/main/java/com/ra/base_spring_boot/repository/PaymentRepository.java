package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Page<Payment> findPaymentsByInvoicePatient_Id(Pageable pageable, Long id);

    Page<Payment> findPaymentsByInvoice_Id(Pageable pageable, Long invoiceId);
}
