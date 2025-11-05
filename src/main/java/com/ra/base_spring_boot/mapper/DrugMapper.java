package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.req.DrugRequest;
import com.ra.base_spring_boot.dto.resp.DrugDetailResponse;
import com.ra.base_spring_boot.dto.resp.DrugResponse;
import com.ra.base_spring_boot.model.Drug;
import org.springframework.stereotype.Component;

@Component
public class DrugMapper {
    public DrugDetailResponse toDetailResponse(Drug drug) {
        if (drug == null) return null;
        return DrugDetailResponse.builder()
                .id(drug.getId())
                .drugCode(drug.getDrugCode())
                .name(drug.getName())
                .type(drug.getType())
                .unit(drug.getUnit())
                .stockQuantity(drug.getStockQuantity())
                .price(drug.getPrice())
                .manufacturer(drug.getManufacturer())
                .expiryDate(drug.getExpiryDate())
                .createdBy(drug.getCreatedBy() != null ? drug.getCreatedBy().getUsername() : "System")
                .createdDate(drug.getCreatedDate())
                .updatedBy(drug.getUpdatedBy() != null ? drug.getUpdatedBy().getUsername() : null)
                .updatedDate(drug.getUpdatedDate())
                .build();
    }

    public DrugResponse toResponse(Drug drug) {
        if (drug == null) return null;
        return DrugResponse.builder()
                .id(drug.getId())
                .name(drug.getName())
                .type(drug.getType())
                .stockQuantity(drug.getStockQuantity())
                .price(drug.getPrice())
                .manufacturer(drug.getManufacturer())
                .expiryDate(drug.getExpiryDate())
                .build();
    }

    public Drug toEntity(DrugRequest request) {
        if (request == null) return null;
        return Drug.builder()
                .drugCode(request.getDrugCode())
                .name(request.getName())
                .type(request.getType())
                .unit(request.getUnit())
                .stockQuantity(request.getStockQuantity())
                .price(request.getPrice())
                .manufacturer(request.getManufacturer())
                .expiryDate(request.getExpiryDate())
                .build();
    }

    public void updateDrugFromRequest(DrugRequest request, Drug drug) {
        drug.setDrugCode(request.getDrugCode());
        drug.setName(request.getName());
        drug.setType(request.getType());
        drug.setUnit(request.getUnit());
        drug.setStockQuantity(request.getStockQuantity());
        drug.setPrice(request.getPrice());
        drug.setManufacturer(request.getManufacturer());
        drug.setExpiryDate(request.getExpiryDate());
    }
}
