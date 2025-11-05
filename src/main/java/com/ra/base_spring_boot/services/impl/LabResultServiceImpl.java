package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.LabResultDTO;
import com.ra.base_spring_boot.dto.resp.LabResultResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.file_storage.CloudinaryService;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.LabRequest;
import com.ra.base_spring_boot.model.LabResult;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.LabResultRepository;
import com.ra.base_spring_boot.services.*;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LabResultServiceImpl implements LabResultService {
    private final LabResultRepository labResultRepository;
    private final LabRequestService labRequestService;
    private final DoctorService doctorService;
    private final CloudinaryService cloudinaryService;
    private final UserService userService;
    private final UserRoleValidator userRoleValidator;

    @Override
    public LabResult findById(Long id) {
        return labResultRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Lab test not found"));
    }

    @Override
    public Page<LabResultResponse> getAllLabResults(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size, Sort.by(Sort.Direction.DESC, "verifiedDate"));
        return labResultRepository.findAll(pageable).map(
                labResult ->  new LabResultResponse(
                        labResult.getId(),
                        labResult.getLabRequest().getId(),
                        labResult.getResultValue(),
                        labResult.getResultFile(),
                        labResult.getNote()
                )
        );
    }

    @Override
    public List<LabResultResponse> getLabResultsByCurrentPatient() {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if(!userRoleValidator.isPatient(currentUser)) {
            throw new HttpForbidden("You are not allowed to access this patient");
        }
        return labResultRepository.findAllByCurrentPatient(currentUser.getId());
    }

    @Override
    public LabResult addLabResult(LabResultDTO request) {
        LabRequest labRequest = labRequestService.findById(request.getLabRequestId());

        String fileUrl = null;
        if (request.getResultFile() != null){
            try{
                fileUrl = cloudinaryService.uploadImage(request.getResultFile());
            } catch (Exception e){
                throw new HttpBadRequest("File upload failed");
            }
        }

        LabResult labResult = LabResult.builder()
                .labRequest(labRequest)
                .resultValue(request.getResultValue())
                .resultFile(fileUrl)
                .note(request.getNote())
                .build();
        return labResultRepository.save(labResult);
    }

    @Override
    public void updateLabResult(Long id, LabResultDTO request) {
        LabResult existingLabResult = findById(id);
        LabRequest labRequest = labRequestService.findById(request.getLabRequestId());

        String fileUrl = existingLabResult.getResultFile();
        if (request.getResultFile() != null && !request.getResultFile().isEmpty()){
            try{
                fileUrl = cloudinaryService.uploadImage(request.getResultFile());
            } catch (Exception e){
                throw new HttpBadRequest("File upload failed");
            }
        }

        existingLabResult.setLabRequest(labRequest);
        existingLabResult.setResultValue(request.getResultValue());
        existingLabResult.setResultFile(fileUrl);
        existingLabResult.setNote(request.getNote());
        labResultRepository.save(existingLabResult);
    }

    @Override
    public void deleteLabResult(Long id) {
        LabResult existingLabResult = findById(id);
        labResultRepository.delete(existingLabResult);
    }

    @Override
    public void verifyLabResult(Long labResultId) {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if(!userRoleValidator.isDoctor(currentUser)){
            throw new HttpForbidden("You don't have permission to perform this operation");
        }
        LabResult existingLabResult = findById(labResultId);
        Doctor doctor = doctorService.findById(currentUser.getId());
        existingLabResult.setDoctor(doctor);
        labResultRepository.save(existingLabResult);
    }
}
