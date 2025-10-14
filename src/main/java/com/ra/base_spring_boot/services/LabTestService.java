package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.LabTestRequest;
import com.ra.base_spring_boot.model.LabTest;
import org.springframework.data.domain.Page;

public interface LabTestService {
    LabTest findById(Long id);

    Page<LabTest> getAllLabTests(int page, int size);

    LabTest addLabTest(LabTestRequest request);

    void updateLabTest(Long id, LabTestRequest request);

    void deleteLabTest(Long id);
}
