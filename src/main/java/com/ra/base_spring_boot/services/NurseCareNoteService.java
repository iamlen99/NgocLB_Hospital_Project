package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.CareNoteRequest;
import com.ra.base_spring_boot.dto.req.VitalSignRequest;
import com.ra.base_spring_boot.dto.resp.CareNoteResponse;
import com.ra.base_spring_boot.model.CareNote;
import org.springframework.data.domain.Page;

import java.util.List;

public interface NurseCareNoteService {
    CareNote findCareNoteById(Long careNoteId);

    CareNote createCareNote(CareNoteRequest careNoteRequest, List<VitalSignRequest> vitalSignRequests);

    void deleteVitalCareNote(Long careNoteId, List<Long> vitalSignIds);

    void addVitalCareNote(Long careNoteId, List<VitalSignRequest> vitalSignRequests);

    Page<CareNoteResponse> findAllCareNoteInDepartment(int page, int size, Long departmentId, Long patientId);
}
