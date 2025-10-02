package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Drug;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DrugRepository extends JpaRepository<Drug, Long> {
    boolean existsByDrugCode(String drugCode);
}
