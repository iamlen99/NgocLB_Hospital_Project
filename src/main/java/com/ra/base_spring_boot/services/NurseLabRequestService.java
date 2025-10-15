package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.resp.LabRequestResponse;
import com.ra.base_spring_boot.model.LabRequest;
import org.springframework.data.domain.Page;

public interface NurseLabRequestService {
    LabRequest findLabRequestById(Long id);

    Page<LabRequestResponse> findAllLabRequestInDepartment(int page, int size, Long labTestId, Long departmentId);

    LabRequest updateLabRequestCollected(Long departmentId, Long id);

    LabRequest updateLabRequestTransfer(Long departmentId, Long id);
}
