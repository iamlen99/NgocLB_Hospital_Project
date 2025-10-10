package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.LabRequestResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.model.LabRequest;
import com.ra.base_spring_boot.model.constants.LabRequestStatus;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.NurseLabRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NurseLabRequestServiceImpl implements NurseLabRequestService {
    private final LabRequestRepository labRequestRepository;

    public LabRequest findLabRequestById(Long id) {
        return labRequestRepository.findById(id).orElseThrow(() -> new HttpBadRequest("Lab Request Not Found"));
    }

    public Page<LabRequestResponse> findAllLabRequestInDepartment(int page, int size, Long labTestId, Long departmentId) {
        return labRequestRepository.findPendingByDepartmentAndLabTest(PageRequest.of(page, size), departmentId, labTestId)
                .map(
                        labRequest -> new LabRequestResponse(
                                labRequest.getId(),
                                labRequest.getVisitEncounter().getId(),
                                labRequest.getVisitEncounter().getVisitDate(),
                                labRequest.getLabTest().getId(),
                                labRequest.getLabTest().getName(),
                                labRequest.getDoctor().getDepartment().getId(),
                                labRequest.getDoctor().getDepartment().getName(),
                                labRequest.getDoctor().getId(),
                                labRequest.getDoctor().getUser().getUsername(),
                                labRequest.getStatus().toString(),
                                labRequest.getRequestedDate()
                        )
                );
    }

    public LabRequest updateLabRequestCollected(Long departmentId, Long id) {
        LabRequest labRequest = labRequestRepository.findLabRequestByIdAndDoctor_Department_Id(id, departmentId);
        labRequest.setStatus(LabRequestStatus.COLLECTED);
        return labRequestRepository.save(labRequest);
    }

    public LabRequest updateLabRequestTransfer(Long departmentId, Long id) {
        LabRequest labRequest = labRequestRepository.findLabRequestByIdAndDoctor_Department_Id(id, departmentId);
        labRequest.setStatus(LabRequestStatus.TRANSFERRED);
        return labRequestRepository.save(labRequest);
    }
}
