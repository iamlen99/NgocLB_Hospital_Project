package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.req.InventoryLogRequest;
import com.ra.base_spring_boot.dto.resp.InventoryLogResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.model.Drug;
import com.ra.base_spring_boot.model.InventoryLog;
import com.ra.base_spring_boot.model.constants.TransitionType;
import com.ra.base_spring_boot.services.DrugService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryLogMapper {
    private final DrugService drugService;

    public InventoryLogResponse toResponse(InventoryLog inventoryLog) {
        if (inventoryLog == null) return null;
        return InventoryLogResponse.builder()
                .id(inventoryLog.getId())
                .drugName(inventoryLog.getDrug().getName())
                .transitionType(inventoryLog.getTransitionType().name())
                .quantity(inventoryLog.getQuantity())
                .transitionDate(inventoryLog.getTransitionDate())
                .build();
    }

    public InventoryLog toEntity(InventoryLogRequest request) {
        Drug drug = drugService.findById(request.getDrugId());
        TransitionType transitionTypeEnum;
        try {
            transitionTypeEnum = TransitionType.valueOf(request.getTransitionType());
        } catch (Exception e) {
            throw new HttpBadRequest("TransitionType invalid: " + request.getTransitionType());
        }
        return InventoryLog.builder()
                .drug(drug)
                .transitionType(transitionTypeEnum)
                .quantity(request.getQuantity())
                .transitionDate(request.getTransitionDate())
                .build();
    }
}
