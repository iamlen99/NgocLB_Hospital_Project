package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.LabRequestDTO;
import com.ra.base_spring_boot.model.LabRequest;
import org.springframework.data.domain.Page;

public interface LabRequestService {
    LabRequest findById(Long id);

    Page<LabRequest> getAllLabRequests(int page, int size);

    LabRequest addLabRequest(LabRequestDTO request);
}
