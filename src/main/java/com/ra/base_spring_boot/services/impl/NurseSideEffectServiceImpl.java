package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.SideEffectReportRequest;
import com.ra.base_spring_boot.model.MedicationOrder;
import com.ra.base_spring_boot.model.SideEffectReport;
import com.ra.base_spring_boot.model.constants.SideEffectSeverity;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NurseSideEffectServiceImpl implements NurseSideEffectService {
    private final SideEffectReportRepository sideEffectReportRepository;
    private final NurseMedicationOrderService  nurseMedicationOrderService;
    private final NurseCareNoteService  nurseCareNoteService;

    public SideEffectReport createSideEffectReport(SideEffectReportRequest sideEffectReportRequest, Long medicationOrderId) {
        MedicationOrder medicationOrder = nurseMedicationOrderService.findMedicationOrderById(medicationOrderId);
        SideEffectReport sideEffectReport = SideEffectReport.builder()
                .medicationOrder(medicationOrder)
                .careNote(nurseCareNoteService.findCareNoteById(sideEffectReportRequest.getCareNoteId()))
                .description(sideEffectReportRequest.getDescription())
                .severity(SideEffectSeverity.valueOf(sideEffectReportRequest.getSeverity()))
                .actionTaken(sideEffectReportRequest.getActionTaken())
                .build();
        return sideEffectReportRepository.save(sideEffectReport);
    }
}
