package com.ra.base_spring_boot.services.impl.reportImpl;

import com.ra.base_spring_boot.dto.resp.DrugReport;
import com.ra.base_spring_boot.repository.DrugRepository;
import com.ra.base_spring_boot.services.report.DrugReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DrugReportServiceImpl implements DrugReportService {
    private final DrugRepository drugRepository;

    @Override
    public DrugReport getDrugReport() {
        return drugRepository.getDrugSummaryReport();
    }
}
