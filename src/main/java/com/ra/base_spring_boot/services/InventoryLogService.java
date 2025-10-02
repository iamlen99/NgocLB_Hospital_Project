package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.InventoryLogRequest;
import com.ra.base_spring_boot.model.InventoryLog;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryLogService {
    void logInventoryTransaction(InventoryLogRequest request);

    Page<InventoryLog> getInventoryLogs(int page, int size);
}
