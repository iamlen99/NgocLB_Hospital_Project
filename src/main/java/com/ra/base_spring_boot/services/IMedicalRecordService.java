package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.MedicalRecordAccessUpdate;
import com.ra.base_spring_boot.dto.req.MedicalRecordRequest;
import com.ra.base_spring_boot.dto.resp.RecordResponse;
import com.ra.base_spring_boot.model.MedicalRecord;
import org.springframework.data.domain.Page;

public interface IMedicalRecordService {
    Page<MedicalRecordRequest> listMedicalRecords(int page, int pageSize);
    MedicalRecord getById(Long id);
    MedicalRecord updateMedicalRecord(Long recordId, MedicalRecordAccessUpdate request);

    MedicalRecord findById(Long id);
    Page<RecordResponse> findAllByDepartmentId(Long departmentId, int page, int size);
    MedicalRecord findByIdAndDepartmentId(Long id, Long departmentId);
}
