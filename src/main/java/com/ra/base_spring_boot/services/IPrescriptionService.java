package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.PrescriptionDetailRequest;
import com.ra.base_spring_boot.dto.req.PrescriptionRequest;
import com.ra.base_spring_boot.dto.resp.PrescriptionDetailResponse;
import com.ra.base_spring_boot.dto.resp.PrescriptionResponse;
import com.ra.base_spring_boot.model.Prescription;
import com.ra.base_spring_boot.model.PrescriptionDetail;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IPrescriptionService {
    Prescription findPrescriptionById(Long id);

    PrescriptionDetail findPrescriptionDetailById(Long id);

    Page<PrescriptionDetailResponse> findByPrescriptionId(Long id, int page, int size);

    Prescription createPrescription(PrescriptionRequest prescriptionRequest, List<PrescriptionDetailRequest> prescriptionDetailRequests);

    Prescription createPrescriptionList(Long id, List<PrescriptionDetailRequest> prescriptionDetailRequestList);

    PrescriptionDetail createPrescriptionDetail(PrescriptionDetailRequest prescriptionDetailRequest, Long id);

    void deleteDetailByDrug(Long id, Long drugId);

    void deleteById(Long id);

    Prescription updatePrescription(Long id, PrescriptionRequest prescriptionRequest, List<PrescriptionDetailRequest> prescriptionDetailRequests);

    List<PrescriptionResponse> findAllByCurrentPatient(int page, int size);
}
