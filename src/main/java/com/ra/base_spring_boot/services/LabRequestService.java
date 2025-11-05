package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.LabRequestDTO;
import com.ra.base_spring_boot.dto.resp.LabRequestResp;
import com.ra.base_spring_boot.dto.resp.LabRequestResponse;
import com.ra.base_spring_boot.model.LabRequest;
import org.springframework.data.domain.Page;

public interface LabRequestService {
    LabRequest findById(Long id);

    Page<LabRequestResp> getAllLabRequests(int page, int size);

    LabRequestResp addLabRequest(LabRequestDTO request);
}
