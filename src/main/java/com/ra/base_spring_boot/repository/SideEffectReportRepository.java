package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.SideEffectReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SideEffectReportRepository extends JpaRepository<SideEffectReport, Long> {
}
