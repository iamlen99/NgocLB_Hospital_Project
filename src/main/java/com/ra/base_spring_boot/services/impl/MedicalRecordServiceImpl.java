package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.MedicalRecordAccessUpdate;
import com.ra.base_spring_boot.dto.req.MedicalRecordRequest;
import com.ra.base_spring_boot.dto.resp.MedicalRecordResponse;
import com.ra.base_spring_boot.dto.req.VisitEncounterRequest;
import com.ra.base_spring_boot.dto.resp.RecordResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.MedicalRecord;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.VisitEncounter;
import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
import com.ra.base_spring_boot.repository.IMedicalRecordRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements IMedicalRecordService {
    private final IMedicalRecordRepository medicalRecordRepository;
    private final IUserService userService;
    private final UserRoleValidator userRoleValidator;
    private final UserRoleRepository userRoleRepository;


    public Page<MedicalRecordResponse> listMedicalRecords(int page, int pageSize) {
        PageRequest pageRequest = PageRequest.of(page, pageSize);
        return medicalRecordRepository.findAll(pageRequest).map(medicalRecord -> new MedicalRecordResponse(
                medicalRecord.getDoctor().getUser().getUsername(),
                medicalRecord.getPatient().getFullName(),
                medicalRecord.getStatus().toString()
        ));
    }

    public MedicalRecord getById(Long id) {
        MedicalRecord medicalRecord = findById(id);
        User currentUser = userService.getAuthenticatedUser().getUser();
        boolean flag = true;
        if (medicalRecord.getAccessibleUsers() == null) {
            flag = false;
        } else {
            for (User user : medicalRecord.getAccessibleUsers()) {
                if (currentUser.getUsername().equals(user.getUsername())) {
                    break;
                }
            }
        }
        if (userRoleValidator.isAdmin(currentUser) || flag) {
            return medicalRecordRepository.findById(id).orElseThrow(() -> new HttpNotFound("Medical Record Not Found"));
        }
        throw new HttpForbidden("User is not Admin or User don't have access to this record");
    }

    public MedicalRecord updateMedicalRecord(Long recordId, MedicalRecordAccessUpdate request) {
        MedicalRecord medicalRecord = getById(recordId);
        if (request.getUserIdList() != null && !request.getUserIdList().isEmpty()) {
            List<User> users = userService.findAllByIds(request.getUserIdList());
            if (users.size() != request.getUserIdList().size()) {
                throw new IllegalArgumentException("Some user IDs are invalid");
            }
            if (medicalRecord.getAccessibleUsers() == null) {
                medicalRecord.setAccessibleUsers(new ArrayList<>());
            }
            for (User user : users) {
                if (!medicalRecord.getAccessibleUsers().contains(user)) {
                    medicalRecord.getAccessibleUsers().add(user);
                }
            }
        }
        if (request.getMedicalRecordStatus() != null) {
            try {
                medicalRecord.setStatus(
                        MedicalRecordStatus.valueOf(request.getMedicalRecordStatus().toUpperCase())
                );
            } catch (IllegalArgumentException e) {
                throw new HttpBadRequest("Invalid medical record status");
            }
        }
        return medicalRecordRepository.save(medicalRecord);
    }

    public MedicalRecord findById(Long id) {
        return medicalRecordRepository.findById(id).orElseThrow(() -> new HttpNotFound("MedicalRecord with id " + id + " not found!"));
    }

    public Page<RecordResponse> findAllByDepartmentId(Long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return medicalRecordRepository.findAllMedicalRecordsByDepartmentId(departmentId, pageable);
    }

    @Override
    public Page<RecordResponse> findAllByCurrentDoctor(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            return medicalRecordRepository.findAllMedicalRecordsByDoctorId(user.getId(), pageable);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    public MedicalRecord findByIdAndDepartmentId(Long id, Long departmentId) {
        return medicalRecordRepository.findByIdAndDepartmentId(id, departmentId)
                .orElseThrow(() -> new HttpNotFound("MedicalRecord not found!"));
    }

    @Override
    public MedicalRecord findByIdAndCurrentDoctorId(Long id) {
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            medicalRecordRepository.findByIdAndCurrentDoctorId(id, user.getId())
                    .orElseThrow(() -> new HttpNotFound("MedicalRecord not found!"));
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    @Override
    public MedicalRecord addMedicalRecord(MedicalRecordRequest request) {
        return null;
    }

    @Override
    public VisitEncounter addVisitEncounter(Long mediaRecordId, VisitEncounterRequest request) {
        MedicalRecord record = findById(mediaRecordId);
        return VisitEncounter.builder()
                .medicalRecord(record)
                .visitDate(LocalDateTime.now())
                .symptoms(request.getSymptoms())
                .diagnosis(request.getDiagnosis())
                .treatmentPlan(request.getTreatmentPlan())
                .followUpDate(request.getFollowUpDate())
                .build();
    }
}
