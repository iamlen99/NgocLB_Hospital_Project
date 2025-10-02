package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long>
{
    boolean existsByName(String name);
}
