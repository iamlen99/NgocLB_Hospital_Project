package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.AlertRequest;
import com.ra.base_spring_boot.dto.resp.AlertResponse;
import com.ra.base_spring_boot.model.Alert;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.constants.SideEffectSeverity;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.DepartmentService;
import com.ra.base_spring_boot.services.IDoctorService;
import com.ra.base_spring_boot.services.NurseAlertService;
import com.ra.base_spring_boot.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NurseAlertServiceImpl implements NurseAlertService {
    private final PatientService patientService;
    private final IDoctorService doctorService;
    private final AlertRepository alertRepository;


    public Alert createAlert(AlertRequest alertRequest) {
        Patient patient = patientService.findById(alertRequest.getPatientId());
        Doctor nurse = doctorService.findById(alertRequest.getNurseId());
        Alert alert = Alert.builder()
                .patient(patient)
                .nurse(nurse)
                .title(alertRequest.getTitle())
                .description(alertRequest.getDescription())
                .severity(SideEffectSeverity.valueOf(alertRequest.getSeverity()))
                .build();
        return alertRepository.save(alert);
    }

    public Page<AlertResponse> getAlertListInDepartment(int page, int size, Long departmentId, Long patientId) {
        return alertRepository.findAlertsByNurse_Department_IdAndPatient_Id(PageRequest.of(page, size), departmentId, patientId)
                .map(
                        alerts -> new AlertResponse(
                                alerts.getId(),
                                alerts.getPatient().getId(),
                                alerts.getPatient().getFullName(),
                                alerts.getNurse().getId(),
                                alerts.getNurse().getUser().getUsername(),
                                alerts.getNurse().getDepartment().getId(),
                                alerts.getNurse().getDepartment().getName(),
                                alerts.getTitle(),
                                alerts.getDescription(),
                                alerts.getSeverity().toString(),
                                alerts.getCreatedBy().getId(),
                                alerts.getCreatedDate()
                        )
                )
                ;
    }
}
