package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.MedicationOrderRequestStatus;
import com.ra.base_spring_boot.dto.resp.MedicationOrderResponse;
import com.ra.base_spring_boot.model.MedicationOrder;
import org.springframework.data.domain.Page;

public interface NurseMedicationOrderService {
    MedicationOrder findMedicationOrderById(Long medicationOrderId);

    Page<MedicationOrderResponse> findAllMedicationOrderInDepartment(int page, int size, Long departmentId);

    MedicationOrder updateStatus(MedicationOrderRequestStatus medicationOrderRequestStatus, Long id);

}
