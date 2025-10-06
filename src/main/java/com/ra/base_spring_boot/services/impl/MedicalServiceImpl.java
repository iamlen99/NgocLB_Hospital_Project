package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.MedicalRecordAccessUpdate;
import com.ra.base_spring_boot.dto.req.MedicalRecordRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
import com.ra.base_spring_boot.repository.IMedicalRecordRepository;
import com.ra.base_spring_boot.services.IMedicalRecordService;
import com.ra.base_spring_boot.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MedicalServiceImpl implements IMedicalRecordService {
    @Autowired
    private IMedicalRecordRepository medicalRecordRepository;
    @Autowired
    private IUserService userService;

    public Page<MedicalRecordRequest> listMedicalRecords(int page, int pageSize) {
        PageRequest pageRequest = PageRequest.of(page, pageSize);
        return medicalRecordRepository.findAll(pageRequest).map(medicalRecord -> new MedicalRecordRequest(
                medicalRecord.getDoctor().getUser().getUsername(),
                medicalRecord.getPatient().getFullName(),
                medicalRecord.getStatus().toString()
        ));
    }

    public MedicalRecord getById(Long id) {
        return medicalRecordRepository.findById(id).orElseThrow(() -> new HttpNotFound("Medical Record Not Found"));
    }

    public MedicalRecord updateMedicalRecord(Long recordId, MedicalRecordAccessUpdate request) {
        MedicalRecord medicalRecord = getById(recordId);
        if (request.getUserIdList() != null && !request.getUserIdList().isEmpty()) {
            List<User> users = userService.findAllByIds(request.getUserIdList());
            if (medicalRecord.getUserList() == null) {
                medicalRecord.setUserList(new ArrayList<>());
            }
            for (User user : users) {
                if (!medicalRecord.getUserList().contains(user)) {
                    medicalRecord.getUserList().add(user);
                }
            }
        }
        if (request.getMedicalRecordStatus() != null) {
            medicalRecord.setStatus(MedicalRecordStatus.valueOf(request.getMedicalRecordStatus().toUpperCase()));
        }
        return medicalRecordRepository.save(medicalRecord);
    }
}
