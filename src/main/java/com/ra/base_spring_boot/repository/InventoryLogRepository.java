package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLogRepository extends JpaRepository<InventoryLog, Long> {
}
