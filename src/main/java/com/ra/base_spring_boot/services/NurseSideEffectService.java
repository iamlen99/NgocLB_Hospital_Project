package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.SideEffectReportRequest;
import com.ra.base_spring_boot.model.SideEffectReport;

public interface NurseSideEffectService {
    SideEffectReport createSideEffectReport(SideEffectReportRequest sideEffectReportRequest, Long medicationOrderId);
}
