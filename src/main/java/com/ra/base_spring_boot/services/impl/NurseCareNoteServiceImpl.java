package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.CareNoteRequest;
import com.ra.base_spring_boot.dto.req.VitalSignRequest;
import com.ra.base_spring_boot.dto.resp.CareNoteResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.model.CareNote;
import com.ra.base_spring_boot.model.VitalSign;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NurseCareNoteServiceImpl implements NurseCareNoteService {
    private final PatientService patientService;
    private final VitalSignRepository vitalSignRepository;
    private final DepartmentService departmentService;
    private final IDoctorService doctorService;
    private final CareNoteRepository careNoteRepository;
    private final NurseVitalService nurseVitalService;

    public CareNote findCareNoteById(Long careNoteId) {
        return careNoteRepository.findById(careNoteId).orElseThrow(() -> new HttpBadRequest("CareNote Not Found"));
    }

    public CareNote createCareNote(CareNoteRequest careNoteRequest, List<VitalSignRequest> vitalSignRequests) {
        if (vitalSignRequests != null && !vitalSignRequests.isEmpty()) {
            if (careNoteRequest.getVitalSigns() == null) {
                careNoteRequest.setVitalSigns(new ArrayList<>());
            }
            for (VitalSignRequest vitalSignRequest : vitalSignRequests) {
                VitalSign vitalSign = nurseVitalService.findVitalSignById(vitalSignRequest.getId());
                if (vitalSign != null) {
                    vitalSignRequests.add(vitalSignRequest);
                    vitalSignRepository.save(vitalSign);
                }
            }
        }
        CareNote careNote = CareNote.builder()
                .nurse(doctorService.findById(careNoteRequest.getNurseId()))
                .patient(patientService.findById(careNoteRequest.getPatientId()))
                .department(departmentService.findById(careNoteRequest.getDepartmentId()))
                .note(careNoteRequest.getNote())
                .vitalSigns(careNoteRequest.getVitalSigns())
                .build();
        return careNoteRepository.save(careNote);
    }

    public void deleteVitalCareNote(Long careNoteId, List<Long> vitalSignIds) {
        CareNote careNote = findCareNoteById(careNoteId);
        boolean exists = false;
        if (careNote.getVitalSigns() != null && !careNote.getVitalSigns().isEmpty()) {
            Iterator<VitalSign> vitalSigns = careNote.getVitalSigns().iterator();
            while (vitalSigns.hasNext()) {
                VitalSign vitalSign = vitalSigns.next();
                if (vitalSignIds.contains(vitalSign.getId())) {
                    vitalSigns.remove();
                    vitalSignRepository.delete(vitalSign);
                    exists = true;
                }
            }
        }
        if (!exists) {
            throw new HttpBadRequest("VitalSign Not Found");
        }
        careNoteRepository.save(careNote);
    }

    public void addVitalCareNote(Long careNoteId, List<VitalSignRequest> vitalSignRequests) {
        CareNote careNote = findCareNoteById(careNoteId);
        for (VitalSignRequest vitalSignRequest : vitalSignRequests) {
            VitalSign vitalSign = nurseVitalService.findVitalSignById(vitalSignRequest.getId());
            if (vitalSign != null) {
                careNote.getVitalSigns().add(vitalSign);
                vitalSign.setCareNote(careNote);
                vitalSignRepository.save(vitalSign);
                careNoteRepository.save(careNote);
            }
        }
    }

    public Page<CareNoteResponse> findAllCareNoteInDepartment(int page, int size, Long departmentId, Long patientId) {
        return careNoteRepository.findCareNotesByDepartment_IdAndPatient_Id(PageRequest.of(page, size), departmentId, patientId)
                .map(careNote -> new CareNoteResponse(
                                careNote.getId(),
                                careNote.getPatient().getId(),
                                careNote.getPatient().getFullName(),
                                careNote.getNurse().getId(),
                                careNote.getNurse().getUser().getUsername(),
                                careNote.getDepartment().getId(),
                                careNote.getDepartment().getName(),
                                careNote.getVitalSigns().stream().toList(),
                                careNote.getNote(),
                                careNote.getCreatedDate().toLocalDate()
                        )
                );
    }

}
