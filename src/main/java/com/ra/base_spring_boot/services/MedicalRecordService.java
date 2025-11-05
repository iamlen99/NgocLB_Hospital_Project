package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.*;
import com.ra.base_spring_boot.dto.resp.MedicalRecordDetail;
import com.ra.base_spring_boot.dto.resp.MedicalRecordResponse;
import com.ra.base_spring_boot.dto.resp.RecordResponse;
import com.ra.base_spring_boot.dto.resp.VisitEncounterResponse;
import com.ra.base_spring_boot.model.MedicalRecord;
import com.ra.base_spring_boot.model.VisitEncounter;
import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
import org.springframework.data.domain.Page;

public interface MedicalRecordService {
    Page<MedicalRecordResponse> listMedicalRecords(int page, int pageSize);
    MedicalRecord getById(Long id);
    MedicalRecord updateMedicalRecord(Long recordId, MedicalRecordAccessUpdate request);

    MedicalRecord findById(Long id);
    Page<RecordResponse> findAllByDepartmentId(Long departmentId, int page, int size);
    Page<RecordResponse> findAllByCurrentDoctor(int page, int size);
    Page<RecordResponse> findAllByCurrentPatient(int page, int size);

    MedicalRecordDetail findByIdAndDepartmentId(Long id, Long departmentId);
    MedicalRecordDetail findByIdAndCurrentDoctorId(Long id);

    MedicalRecord addMedicalRecord(MedicalRecordRequest request);
    VisitEncounterResponse addVisitEncounter(Long medicalRecordId, VisitEncounterRequest request);

    void changeStatus(Long medicalRecordId, MedicalRecordStatus status);
    void referralPatient(Long medicalRecordId, ReferralRequest request);
    void consultDoctor(Long medicalRecordId, ConsultRequest request);
}
