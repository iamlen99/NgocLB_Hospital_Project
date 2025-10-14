package com.ra.base_spring_boot.controller;

import com.ra.base_spring_boot.dto.ResponseWrapper;
import com.ra.base_spring_boot.dto.req.PaymentRequest;
import com.ra.base_spring_boot.services.PatientInvoiceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/patient/invoices")
public class PatientInvoiceController {
    @Autowired
    private PatientInvoiceService patientInvoiceService;

    @GetMapping
    public ResponseEntity<?> getInvoiceList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .data(patientInvoiceService.findAllByPatientId(page, size))
                        .status(HttpStatus.OK)
                        .code(200)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getInvoiceById(@PathVariable Long id) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .code(200)
                        .status(HttpStatus.OK)
                        .data(patientInvoiceService.findInvoiceById(id))
                        .build()
        );
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<?> createPayment(@PathVariable Long id,@Valid @RequestBody PaymentRequest paymentRequest) {
        return ResponseEntity.created(URI.create("/api/patient/invoices/{id}/pay")).body(
                ResponseWrapper.builder()
                        .data(patientInvoiceService.createPayment(paymentRequest, id))
                        .status(HttpStatus.CREATED)
                        .code(200)
                        .build()
        );
    }

    @GetMapping("/{id}/receipt")
    public ResponseEntity<?> getPaymentListByInvoice(@PathVariable Long id, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(patientInvoiceService.findAllByInvoiceId(id, page, size))
                        .build()
        );
    }

}
