package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.LabResultDTO;
import com.ra.base_spring_boot.dto.resp.LabResultResponse;
import com.ra.base_spring_boot.model.LabResult;
import org.springframework.data.domain.Page;

import java.util.List;

public interface LabResultService {
    LabResult findById(Long id);

    Page<LabResultResponse> getAllLabResults(int page, int size);

    List<LabResultResponse> getLabResultsByCurrentPatient();

    LabResult addLabResult(LabResultDTO request);

    void updateLabResult(Long id, LabResultDTO request);

    void deleteLabResult(Long id);

    void verifyLabResult(Long labResultId);
}
