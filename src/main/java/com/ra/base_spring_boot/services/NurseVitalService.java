package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.VitalSignRequest;
import com.ra.base_spring_boot.dto.resp.VitalSignResponse;
import com.ra.base_spring_boot.model.VitalSign;
import org.springframework.data.domain.Page;

public interface NurseVitalService {
    VitalSign findVitalSignById(Long vitalSignId);

    VitalSign createVitalSign(VitalSignRequest vitalSignRequest, Long careNoteId);

    Page<VitalSignResponse> findAllVitalSignInDepartment(int page, int size, Long departmentId, Long patientId);
}
