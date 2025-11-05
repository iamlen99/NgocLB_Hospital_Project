package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DrugRequest;
import com.ra.base_spring_boot.dto.resp.DrugDetailResponse;
import com.ra.base_spring_boot.dto.resp.DrugResponse;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.mapper.DrugMapper;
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
    private final DrugMapper drugMapper;

    public Drug findById(Long id)
    {
        return drugRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Drug not found"));
    }

    @Override
    public DrugDetailResponse findDetailById(Long id)
    {
        Drug drug = findById(id);
        return drugMapper.toDetailResponse(drug);
    }

    @Override
    public Page<DrugResponse> getAllDrugs(int page, int size)
    {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return drugRepository.findAll(pageable).map(drugMapper::toResponse);
    }

    @Override
    public DrugDetailResponse addDrug(DrugRequest drugRequest)
    {
        if (drugRepository.existsByDrugCode(drugRequest.getDrugCode())) {
            throw new HttpConflict("Drug code already exists");
        }

        Drug drug = drugMapper.toEntity(drugRequest);
        drugRepository.save(drug);
        return drugMapper.toDetailResponse(drug);
    }

    @Override
    public void updateDrug(Long id, DrugRequest drugRequest)
    {
        Drug existingDrug = findById(id);
        if (!existingDrug.getDrugCode().equals(drugRequest.getDrugCode())
                && drugRepository.existsByDrugCode(drugRequest.getDrugCode())) {
            throw new HttpConflict("Drug code already exists");
        }
        drugMapper.updateDrugFromRequest(drugRequest, existingDrug);
        drugRepository.save(existingDrug);
    }

    @Override
    public void deleteDrug(Long id)
    {
        Drug existingDrug = findById(id);
        drugRepository.delete(existingDrug);
    }
}
