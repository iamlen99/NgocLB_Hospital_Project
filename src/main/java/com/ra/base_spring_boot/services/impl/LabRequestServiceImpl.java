package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.LabRequestDTO;
import com.ra.base_spring_boot.dto.resp.LabRequestResp;
import com.ra.base_spring_boot.dto.resp.LabRequestResponse;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.repository.LabRequestRepository;
import com.ra.base_spring_boot.services.*;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LabRequestServiceImpl implements LabRequestService {
    private final LabRequestRepository labRequestRepository;
    private final VisitEncounterService visitEncounterService;
    private final LabTestService labTestService;
    private final UserService userService;
    private final UserRoleValidator userRoleValidator;
    private final DoctorService doctorService;

    @Override
    public LabRequest findById(Long id) {
        return labRequestRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Lab Request Not Found"));
    }

    @Override
    public Page<LabRequestResp> getAllLabRequests(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return labRequestRepository.findAll(pageable).map(
                labRequest ->  new LabRequestResp(
                        labRequest.getId(),
                        labRequest.getVisitEncounter().getId(),
                        labRequest.getVisitEncounter().getVisitDate(),
                        labRequest.getLabTest().getId(),
                        labRequest.getLabTest().getName(),
                        labRequest.getDoctor().getId(),
                        labRequest.getDoctor().getUser().getProfile().getFullName(),
                        labRequest.getStatus().name(),
                        labRequest.getRequestedDate()
                )
        );
    }

    @Override
    public LabRequestResp addLabRequest(LabRequestDTO request) {
        LabTest labTest = labTestService.findById(request.getTestId());
        VisitEncounter visitEncounter = visitEncounterService.findById(request.getVisitId());
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isDoctor(currentUser)) {
            throw new HttpConflict("You don't have permission to add this lab request");
        }
        Doctor doctor = doctorService.findById(currentUser.getId());
        LabRequest labRequest = LabRequest.builder()
                .visitEncounter(visitEncounter)
                .labTest(labTest)
                .doctor(doctor)
                .build();
        labRequestRepository.save(labRequest);

        return LabRequestResp.builder()
                .id(labRequest.getId())
                .visitEncounterId(visitEncounter.getId())
                .visitDate(visitEncounter.getVisitDate())
                .labTestId(labTest.getId())
                .labTestName(labTest.getName())
                .doctorId(doctor.getId())
                .doctorName(doctor.getUser().getProfile().getFullName())
                .status(labRequest.getStatus().name())
                .requestedDate(labRequest.getRequestedDate())
                .build();
    }
}
