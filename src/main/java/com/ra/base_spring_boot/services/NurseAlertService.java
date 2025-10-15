package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.AlertRequest;
import com.ra.base_spring_boot.dto.resp.AlertResponse;
import com.ra.base_spring_boot.model.Alert;
import org.springframework.data.domain.Page;

public interface NurseAlertService {
    Alert createAlert(AlertRequest alertRequest);

    Page<AlertResponse> getAlertListInDepartment(int page, int size, Long departmentId, Long patientId);
}
