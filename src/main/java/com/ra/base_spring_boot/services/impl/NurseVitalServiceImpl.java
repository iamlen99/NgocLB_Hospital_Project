package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.VitalSignRequest;
import com.ra.base_spring_boot.dto.resp.VitalSignResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.repository.CareNoteRepository;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.repository.VitalSignRepository;
import com.ra.base_spring_boot.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class NurseVitalServiceImpl implements NurseVitalService {
    private final VitalSignRepository vitalSignRepository;
    private final PatientRepository patientRepository;
    private final PatientService patientService;
    private final DepartmentService departmentService;
    private final IDoctorService doctorService;
    private final CareNoteRepository careNoteRepository;
    private final NurseCareNoteService nurseCareNoteService;


    public VitalSign findVitalSignById(Long vitalSignId) {
        return vitalSignRepository.findById(vitalSignId).orElseThrow(() -> new HttpBadRequest("VitalSign Not Found"));
    }

    public VitalSign createVitalSign(VitalSignRequest vitalSignRequest, Long careNoteId) {
        Patient patient = patientService.findById(vitalSignRequest.getPatientId());
        Doctor nurse = doctorService.findById(vitalSignRequest.getNurseId());
        Department department = departmentService.findById(vitalSignRequest.getDepartmentId());
        if (nurse.getDepartment().equals(department)) {
            throw new HttpBadRequest("The nurse can't have the same department as the same patient");
        }
        VitalSign vitalSign = VitalSign.builder()
                .patient(patient)
                .nurse(nurse)
                .department(department)
                .bloodPressure(vitalSignRequest.getBloodPressure())
                .heartRate(vitalSignRequest.getHeartRate())
                .temperature(vitalSignRequest.getTemperature())
                .spo2(vitalSignRequest.getSpo2())
                .note(vitalSignRequest.getNote())
                .build();
        if (patient.getVitalSigns() == null) {
            patient.setVitalSigns(new ArrayList<>());
        }
        patient.getVitalSigns().add(vitalSign);
        patientRepository.save(patient);
        if (careNoteId != null) {
            CareNote careNote = nurseCareNoteService.findCareNoteById(careNoteId);
            careNote.setVitalSigns(patient.getVitalSigns());
            careNoteRepository.save(careNote);
        }
        return vitalSignRepository.save(vitalSign);
    }

    public Page<VitalSignResponse> findAllVitalSignInDepartment(int page, int size, Long departmentId, Long patientId) {
        return vitalSignRepository.findVitalSignsByPatient_IdAndDepartment_Id(PageRequest.of(page, size), departmentId, patientId)
                .map(
                        vitalSign -> new VitalSignResponse(
                                vitalSign.getId(),
                                vitalSign.getPatient().getId(),
                                vitalSign.getPatient().getFullName(),
                                vitalSign.getNurse().getId(),
                                vitalSign.getNurse().getUser().getUsername(),
                                vitalSign.getDepartment().getId(),
                                vitalSign.getDepartment().getName(),
                                vitalSign.getCareNote().getId(),
                                vitalSign.getBloodPressure(),
                                vitalSign.getHeartRate(),
                                vitalSign.getTemperature(),
                                vitalSign.getSpo2(),
                                vitalSign.getNote(),
                                vitalSign.getCreatedDate().toLocalDate()
                        )
                );
    }
}
