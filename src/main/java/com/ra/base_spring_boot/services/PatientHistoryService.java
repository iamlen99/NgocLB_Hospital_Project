package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.resp.PatientHistoryResponse;

public interface PatientHistoryService {
    PatientHistoryResponse findByCurrentPatient();
}
