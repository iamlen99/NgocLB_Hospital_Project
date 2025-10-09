package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.VisitEncounterRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.VisitEncounter;
import com.ra.base_spring_boot.repository.VisitEncounterRepository;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import com.ra.base_spring_boot.services.IVisitEncounterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class VisitEncounterServiceImpl implements IVisitEncounterService {
    private final VisitEncounterRepository visitEncounterRepository;
    private final IMedicalRecordService medicalRecordService;

    public VisitEncounter findById(Long id) {
        return visitEncounterRepository.findById(id).orElseThrow(() -> new HttpNotFound("Can't find VisitEncounter with id:" + id));
    }

    public VisitEncounter createVisitEncounter(VisitEncounterRequest visitEncounterRequest) {
        MedicalRecord medicalRecord = medicalRecordService.getById(visitEncounterRequest.getMedicalRecordId());
        VisitEncounter visitEncounter = VisitEncounter.builder()
                .medicalRecord(medicalRecord)
                .visitDate(visitEncounterRequest.getVisitDate())
                .symptoms(visitEncounterRequest.getSymptoms())
                .diagnosis(visitEncounterRequest.getDiagnosis())
                .followUpDate(visitEncounterRequest.getFollowUpDate())
                .treatmentPlan(visitEncounterRequest.getTreatmentPlan())
                .build();
        return visitEncounterRepository.save(visitEncounter);
    }

    public VisitEncounter updateVisitEncounter(VisitEncounterRequest visitEncounterRequest) {
        VisitEncounter visitEncounter = findById(visitEncounterRequest.getId());
        MedicalRecord medicalRecord = medicalRecordService.getById(visitEncounterRequest.getMedicalRecordId());
        visitEncounter.setMedicalRecord(medicalRecord);
        visitEncounter.setVisitDate(visitEncounterRequest.getVisitDate());
        visitEncounter.setSymptoms(visitEncounterRequest.getSymptoms());
        visitEncounter.setDiagnosis(visitEncounterRequest.getDiagnosis());
        visitEncounter.setFollowUpDate(visitEncounterRequest.getFollowUpDate());
        visitEncounter.setTreatmentPlan(visitEncounterRequest.getTreatmentPlan());
        return visitEncounterRepository.save(visitEncounter);
    }

}
