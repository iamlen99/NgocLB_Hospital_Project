package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.req.VisitEncounterRequest;
import com.ra.base_spring_boot.dto.resp.VisitEncounterResponse;
import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.VisitEncounter;
import com.ra.base_spring_boot.repository.MedicalRecordRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class VisitEncounterMapper {
    private MedicalRecordRepository medicalRecordRepository;
    public VisitEncounter toEntity(VisitEncounterRequest request, MedicalRecord  medicalRecord) {
        return VisitEncounter.builder()
                .medicalRecord(medicalRecord)
                .visitDate(LocalDateTime.now())
                .symptoms(request.getSymptoms())
                .diagnosis(request.getDiagnosis())
                .treatmentPlan(request.getTreatmentPlan())
                .followUpDate(request.getFollowUpDate())
                .build();
    }

    public VisitEncounterResponse toResponse(VisitEncounter encounter) {
        return VisitEncounterResponse.builder()
                .id(encounter.getId())
                .medicalRecordId(encounter.getMedicalRecord().getId())
                .visitDate(encounter.getVisitDate())
                .symptoms(encounter.getSymptoms())
                .diagnosis(encounter.getDiagnosis())
                .treatmentPlan(encounter.getTreatmentPlan())
                .followUpDate(encounter.getFollowUpDate())
                .build();
    }
}
