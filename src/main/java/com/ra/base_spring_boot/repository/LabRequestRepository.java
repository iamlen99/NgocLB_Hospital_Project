package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.LabRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabRequestRepository extends JpaRepository<LabRequest, Long>
{
}
