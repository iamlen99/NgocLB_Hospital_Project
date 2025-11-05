package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.InventoryLogRequest;
import com.ra.base_spring_boot.dto.resp.InventoryLogResponse;
import org.springframework.data.domain.Page;

public interface InventoryLogService {
    void logInventoryTransaction(InventoryLogRequest request);

    Page<InventoryLogResponse> getInventoryLogs(int page, int size);
}
