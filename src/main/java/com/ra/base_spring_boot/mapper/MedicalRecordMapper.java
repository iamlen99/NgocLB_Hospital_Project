package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.resp.MedicalRecordDetail;
import com.ra.base_spring_boot.model.MedicalRecord;
import org.springframework.stereotype.Component;

@Component
public class MedicalRecordMapper {

    public MedicalRecordDetail toDetailResponse(MedicalRecord appointment) {
        return MedicalRecordDetail.builder()
                .id(appointment.getId())
                .patientName(appointment.getPatient().getFullName())
                .doctorName(appointment.getDoctor().getUser().getProfile().getFullName())
                .departmentName(appointment.getDepartment().getName())
                .text(appointment.getText())
                .status(appointment.getStatus())
                .createdBy(appointment.getCreatedBy() != null ? appointment.getCreatedBy().getUsername() : null)
                .createdDate(appointment.getCreatedDate())
                .updatedBy(appointment.getUpdatedBy() != null ? appointment.getUpdatedBy().getUsername() : null)
                .updatedDate(appointment.getUpdatedDate())
                .build();
    }

//    public MedicalRecordResponse toResponse(MedicalRecord appointment) {
//        return MedicalRecordResponse.builder()
//                .id(appointment.getId())
//                .doctorName(appointment.getDoctor().getUser().getProfile().getFullName())
//                .patientName(appointment.getPatient().getFullName())
//                .appointmentDate(appointment.getMedicalRecordDate())
//                .note(appointment.getNote())
//                .build();
//    }
}
