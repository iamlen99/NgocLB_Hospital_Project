package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.LabTestRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.LabTest;
import com.ra.base_spring_boot.repository.LabTestRepository;
import com.ra.base_spring_boot.services.LabTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LabTestServiceImpl implements LabTestService {
    private final LabTestRepository labTestRepository;

    @Override
    public LabTest findById(Long id) {
        return labTestRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Lab test not found"));
    }

    @Override
    public Page<LabTest> getAllLabTests(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return labTestRepository.findAll(pageable);
    }

    @Override
    public LabTest addLabTest(LabTestRequest labTestRequest) {
        LabTest labTest = LabTest.builder()
                .name(labTestRequest.getName())
                .category(labTestRequest.getCategory())
                .normalRange(labTestRequest.getNormalRange())
                .unit(labTestRequest.getUnit())
                .price(labTestRequest.getPrice())
                .build();
        return labTestRepository.save(labTest);
    }

    @Override
    public void updateLabTest(Long id, LabTestRequest labTestRequest) {
        LabTest existingLabTest = findById(id);

        existingLabTest.setName(labTestRequest.getName());
        existingLabTest.setCategory(labTestRequest.getCategory());
        existingLabTest.setNormalRange(labTestRequest.getNormalRange());
        existingLabTest.setUnit(labTestRequest.getUnit());
        existingLabTest.setPrice(labTestRequest.getPrice());
        labTestRepository.save(existingLabTest);
    }

    @Override
    public void deleteLabTest(Long id) {
        LabTest existingLabTest = findById(id);
        labTestRepository.delete(existingLabTest);
    }
}
