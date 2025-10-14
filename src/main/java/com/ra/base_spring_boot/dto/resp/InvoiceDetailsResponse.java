package com.ra.base_spring_boot.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InvoiceDetailsResponse {
    private Long id;

    private Long invoiceVisitEncounterMedicalRecordId;
    private String invoiceVisitEncounterMedicalRecordSymptoms;
    private String invoiceVisitEncounterMedicalRecordDiagnosis;
    private LocalDate invoiceVisitEncounterMedicalRecordFollowUpDate;

    private String invoicePatientName;

    private LocalDateTime VisitEncounterDate;

    private BigDecimal totalAmount;
    private BigDecimal insuranceCovered;
    private BigDecimal patientPayable;

    private String invoiceStatus;

}
