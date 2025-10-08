package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.DrugReport;
import com.ra.base_spring_boot.model.Drug;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DrugRepository extends JpaRepository<Drug, Long> {
    boolean existsByDrugCode(String drugCode);

    @Query("""
        select new com.ra.base_spring_boot.dto.resp.DrugReport(
            count(d.id),
            sum(d.stockQuantity),
            sum(function('ROUND', d.stockQuantity * d.price, 2) ),
            avg(d.price),
            count(distinct d.manufacturer)
        )
        from Drug d
""")
    DrugReport getDrugSummaryReport();
}
