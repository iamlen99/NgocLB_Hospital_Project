package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DrugRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Drug;
import com.ra.base_spring_boot.repository.DrugRepository;
import com.ra.base_spring_boot.services.DrugService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DrugServiceImpl implements DrugService {
    private final DrugRepository drugRepository;

    public Drug findById(Long id) {
        return drugRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Drug not found"));
    }

    @Override
    public Page<Drug> getAllDrugs(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return drugRepository.findAll(pageable);
    }

    @Override
    public Drug addDrug(DrugRequest drugRequest) {
        if (drugRepository.existsByDrugCode(drugRequest.getDrugCode())) {
            throw new HttpConflict("Drug code already exists");
        }

        Drug drug = Drug.builder()
                .drugCode(drugRequest.getDrugCode())
                .name(drugRequest.getName())
                .type(drugRequest.getType())
                .unit(drugRequest.getUnit())
                .stockQuantity(drugRequest.getStockQuantity())
                .price(drugRequest.getPrice())
                .manufacturer(drugRequest.getManufacturer())
                .expiryDate(drugRequest.getExpiryDate())
                .build();
        return drugRepository.save(drug);
    }

    @Override
    public void updateDrug(Long id, DrugRequest drugRequest) {
        Drug existingDrug = findById(id);
        if (!existingDrug.getDrugCode().equals(drugRequest.getDrugCode())
                && drugRepository.existsByDrugCode(drugRequest.getDrugCode())) {
            throw new HttpConflict("Drug code already exists");
        }
        existingDrug.setDrugCode(drugRequest.getDrugCode());
        existingDrug.setName(drugRequest.getName());
        existingDrug.setType(drugRequest.getType());
        existingDrug.setUnit(drugRequest.getUnit());
        existingDrug.setStockQuantity(drugRequest.getStockQuantity());
        existingDrug.setPrice(drugRequest.getPrice());
        existingDrug.setManufacturer(drugRequest.getManufacturer());
        existingDrug.setExpiryDate(drugRequest.getExpiryDate());
        drugRepository.save(existingDrug);
    }

    @Override
    public void deleteDrug(Long id) {
        Drug existingDrug = findById(id);
        drugRepository.delete(existingDrug);
    }
}
