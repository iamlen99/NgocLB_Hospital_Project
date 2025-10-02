package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.InventoryLogRequest;
import com.ra.base_spring_boot.model.Drug;
import com.ra.base_spring_boot.model.InventoryLog;
import com.ra.base_spring_boot.repository.InventoryLogRepository;
import com.ra.base_spring_boot.services.DrugService;
import com.ra.base_spring_boot.services.InventoryLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogInventoryServiceImpl implements InventoryLogService
{
    private final InventoryLogRepository inventoryLogRepository;
    private final DrugService drugService;


    @Override
    public Page<InventoryLog> getInventoryLogs(int page, int size)
    {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return inventoryLogRepository.findAll(pageable);
    }

    @Override
    public void logInventoryTransaction(InventoryLogRequest inventoryLogRequest)
    {
        Drug drug = drugService.findById(inventoryLogRequest.getDrugId());

        InventoryLog inventoryLog = InventoryLog.builder()
                .drug(drug)
                .transitionType(inventoryLogRequest.getTransitionType())
                .quantity(inventoryLogRequest.getQuantity())
                .transitionDate(inventoryLogRequest.getTransitionDate())
                .build();
        inventoryLogRepository.save(inventoryLog);
    }
}
