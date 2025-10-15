package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.MedicationOrderRequestStatus;
import com.ra.base_spring_boot.dto.resp.MedicationOrderResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.model.MedicationOrder;
import com.ra.base_spring_boot.model.constants.MedicationOrderStatus;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.NurseMedicationOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NurseMedicationOrderServiceImpl implements NurseMedicationOrderService {
    private final MedicationOrderRepository medicationOrderRepository;

    public MedicationOrder findMedicationOrderById(Long medicationOrderId) {
        return medicationOrderRepository.findById(medicationOrderId).orElseThrow(() -> new HttpBadRequest("MedicationOrder Not Found"));
    }

    public Page<MedicationOrderResponse> findAllMedicationOrderInDepartment(int page, int size, Long departmentId) {
        return medicationOrderRepository.findMedicationOrdersByDepartment_Id(PageRequest.of(page, size), departmentId)
                .map(
                        medicationOrder -> new MedicationOrderResponse(
                                medicationOrder.getId(),
                                medicationOrder.getDepartment().getId(),
                                medicationOrder.getDepartment().getName(),
                                medicationOrder.getPatient().getId(),
                                medicationOrder.getPatient().getFullName(),
                                medicationOrder.getDoctor().getId(),
                                medicationOrder.getDoctor().getUser().getUsername(),
                                medicationOrder.getNurse().getId(),
                                medicationOrder.getNurse().getUser().getUsername(),
                                medicationOrder.getDrugList().stream().toList(),
                                medicationOrder.getStatus().toString(),
                                medicationOrder.getCreatedBy().getId(),
                                medicationOrder.getCreatedDate()
                        )
                );
    }

    public MedicationOrder updateStatus(MedicationOrderRequestStatus medicationOrderRequestStatus, Long id) {
        MedicationOrder medicationOrder = findMedicationOrderById(id);
        try {
            medicationOrder.setStatus(MedicationOrderStatus.valueOf(medicationOrderRequestStatus.getStatus()));
        } catch (Exception e) {
            throw new HttpBadRequest("Medication Order Not Found or Status only give : PENDING, GIVEN, SKIPPED, REPORTED");
        }
        return medicationOrderRepository.save(medicationOrder);
    }
}
