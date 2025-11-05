package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.DrugRequest;
import com.ra.base_spring_boot.dto.resp.DrugDetailResponse;
import com.ra.base_spring_boot.dto.resp.DrugResponse;
import com.ra.base_spring_boot.model.Drug;
import org.springframework.data.domain.Page;

public interface DrugService {
    Drug findById(Long id);

    DrugDetailResponse findDetailById(Long id);

    Page<DrugResponse> getAllDrugs(int page, int size);

    DrugDetailResponse addDrug(DrugRequest drugRequest);

    void updateDrug(Long id, DrugRequest drugRequest);

    void deleteDrug(Long id);
}
