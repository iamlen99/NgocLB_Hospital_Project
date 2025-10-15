package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.PrescriptionDetailRequest;
import com.ra.base_spring_boot.dto.req.PrescriptionRequest;
import com.ra.base_spring_boot.dto.resp.PrescriptionDetailResponse;
import com.ra.base_spring_boot.dto.resp.PrescriptionResponse;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.repository.PrescriptionDetailRepository;
import com.ra.base_spring_boot.repository.PrescriptionRepository;
import com.ra.base_spring_boot.services.*;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class PrescriptionServiceImpl implements IPrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionDetailRepository prescriptionDetailRepository;
    private final IDoctorService doctorService;
    private final IVisitEncounterService visitEncounterService;
    private final DrugService drugService;
    private final IUserService userService;
    private final UserRoleValidator userRoleValidator;

    public Prescription findPrescriptionById(Long id) {
        return prescriptionRepository.findById(id).orElseThrow(() -> new HttpNotFound("Prescription not found"));
    }

    public PrescriptionDetail findPrescriptionDetailById(Long id) {
        return prescriptionDetailRepository.findById(id).orElseThrow(() -> new HttpNotFound("Prescription detail not found"));
    }

    public Page<PrescriptionDetailResponse> findByPrescriptionId(Long id, int page, int size) {
        return prescriptionDetailRepository.findByPrescription_Id(PageRequest.of(page, size), id).map(prescriptionDetail -> new PrescriptionDetailResponse(
                prescriptionDetail.getId(),
                prescriptionDetail.getDrug().getDrugCode(),
                prescriptionDetail.getDrug().getName(),
                prescriptionDetail.getDosage(),
                prescriptionDetail.getFrequency(),
                prescriptionDetail.getDuration()));
    }

    public Prescription createPrescription(PrescriptionRequest prescriptionRequest, List<PrescriptionDetailRequest> prescriptionDetailRequests) {
        Doctor doctor = doctorService.findById(prescriptionRequest.getDoctorId());
        VisitEncounter visitEncounter = visitEncounterService.findById(prescriptionRequest.getVisitEncounterId());
        Prescription prescription = Prescription.builder().doctor(doctor).visitEncounter(visitEncounter).note(prescriptionRequest.getNote()).build();
        prescriptionRepository.save(prescription);
        if (prescriptionDetailRequests != null && !prescriptionDetailRequests.isEmpty()) {
            List<PrescriptionDetail> prescriptionDetailList = new ArrayList<>();
            for (PrescriptionDetailRequest detailRequest : prescriptionDetailRequests) {
                Drug drug = drugService.findById(detailRequest.getDrugId());
                if (drug == null) {
                    throw new HttpNotFound("Can't found drug");
                }
                PrescriptionDetail detail = new PrescriptionDetail();
                detail.setPrescription(prescription);
                detail.setDosage(detailRequest.getDosage());
                detail.setDrug(drug);
                detail.setDuration(detailRequest.getDuration());
                detail.setDosage(detailRequest.getDosage());
                prescriptionDetailList.add(detail);
                prescriptionDetailRepository.save(detail);
            }
            prescription.setPrescriptionDetailList(prescriptionDetailList);
        }
        return prescriptionRepository.save(prescription);
    }

    public Prescription createPrescriptionList(Long id, List<PrescriptionDetailRequest> prescriptionDetailRequestList) {
        Prescription prescription = findPrescriptionById(id);
        if (prescription.getPrescriptionDetailList() == null || prescription.getPrescriptionDetailList().isEmpty()) {
            prescription.setPrescriptionDetailList(new ArrayList<>());
        }
        for (PrescriptionDetailRequest detailRequest : prescriptionDetailRequestList) {
            Drug drug = drugService.findById(detailRequest.getDrugId());
            if (drug == null) {
                throw new HttpNotFound("Can't found drugs");
            }
            PrescriptionDetail detail = new PrescriptionDetail();
            detail.setPrescription(prescription);
            detail.setDosage(detailRequest.getDosage());
            detail.setPrescription(prescription);
            detail.setDosage(detailRequest.getDosage());
            detail.setDuration(detailRequest.getDuration());
            detail.setDrug(drug);
            prescription.getPrescriptionDetailList().add(detail);
            prescriptionDetailRepository.save(detail);
        }
        return prescriptionRepository.save(prescription);
    }

    public PrescriptionDetail createPrescriptionDetail(PrescriptionDetailRequest prescriptionDetailRequest, Long id) {
        Prescription prescription = findPrescriptionById(id);
        Drug drug = drugService.findById(prescriptionDetailRequest.getDrugId());
        PrescriptionDetail prescriptionDetail = PrescriptionDetail.builder().prescription(prescription).dosage(prescriptionDetailRequest.getDosage()).duration(prescriptionDetailRequest.getDuration()).drug(drug).frequency(prescriptionDetailRequest.getFrequency()).build();
        return prescriptionDetailRepository.save(prescriptionDetail);
    }

    public void deleteDetailByDrug(Long id, Long drugId) {
        Prescription prescription = findPrescriptionById(id);
        Drug drug = drugService.findById(drugId);
        PrescriptionDetail deleteDetailByDrug = null;
        List<PrescriptionDetail> prescriptionDetailList = prescription.getPrescriptionDetailList();
        for (PrescriptionDetail prescriptionDetail : prescriptionDetailList) {
            if (prescriptionDetail.getDrug().equals(drug)) {
                deleteDetailByDrug = prescriptionDetail;
                break;
            }
        }
        if (deleteDetailByDrug != null) {
            prescriptionDetailList.remove(deleteDetailByDrug);
            prescriptionDetailRepository.delete(deleteDetailByDrug);
        } else {
            throw new HttpNotFound("Can't found drugs");
        }
        prescriptionRepository.save(prescription);
    }

    public void deleteById(Long id) {
        if (prescriptionRepository.findById(id).isPresent()) {
            prescriptionRepository.deleteById(id);
        }
    }

    public Prescription updatePrescription(Long id, PrescriptionRequest prescriptionRequest, List<PrescriptionDetailRequest> prescriptionDetailRequests) {
        Prescription prescription = findPrescriptionById(id);
        Doctor doctor = doctorService.findById(prescriptionRequest.getDoctorId());
        VisitEncounter visitEncounter = visitEncounterService.findById(prescriptionRequest.getVisitEncounterId());
        prescription.setDoctor(doctor);
        prescription.setVisitEncounter(visitEncounter);
        prescriptionRepository.save(prescription);
        if (prescriptionDetailRequests != null && !prescriptionDetailRequests.isEmpty()) {
            if (prescription.getPrescriptionDetailList() == null || prescription.getPrescriptionDetailList().isEmpty()) {
                prescription.setPrescriptionDetailList(new ArrayList<>());
            }
            for (PrescriptionDetailRequest prescriptionDetailRequest : prescriptionDetailRequests) {
                Drug drug = drugService.findById(prescriptionDetailRequest.getDrugId());
                if (drug == null) {
                    throw new HttpNotFound("Can't found drugs");
                }
                PrescriptionDetail detail = new PrescriptionDetail();
                detail.setPrescription(prescription);
                detail.setDrug(drug);
                detail.setDosage(prescriptionDetailRequest.getDosage());
                detail.setDuration(prescriptionDetailRequest.getDuration());
                detail.setFrequency(prescriptionDetailRequest.getFrequency());
                prescription.getPrescriptionDetailList().add(detail);
                prescriptionDetailRepository.save(detail);
            }
        }
        return prescriptionRepository.save(prescription);
    }

    @Override
    public List<PrescriptionResponse> findAllByCurrentPatient(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(currentUser)) {
            throw new HttpForbidden("Current user is not a patient");
        }
        return prescriptionRepository.findAllByCurrentPatient(currentUser.getId());
    }
}
