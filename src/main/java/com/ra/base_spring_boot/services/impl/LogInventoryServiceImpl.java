package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.InventoryLogRequest;
import com.ra.base_spring_boot.dto.resp.InventoryLogResponse;
import com.ra.base_spring_boot.mapper.InventoryLogMapper;
import com.ra.base_spring_boot.model.InventoryLog;
import com.ra.base_spring_boot.model.constants.TransitionType;
import com.ra.base_spring_boot.repository.InventoryLogRepository;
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
    private final InventoryLogMapper inventoryLogMapper;

    @Override
    public Page<InventoryLogResponse> getInventoryLogs(int page, int size)
    {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return inventoryLogRepository.findAll(pageable)
                .map(inventoryLogMapper::toResponse);
    }

    @Override
    public void logInventoryTransaction(InventoryLogRequest inventoryLogRequest)
    {
        InventoryLog inventoryLog = inventoryLogMapper.toEntity(inventoryLogRequest);
        inventoryLogRepository.save(inventoryLog);
    }
}
