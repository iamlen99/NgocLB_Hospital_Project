package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.CareNote;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class VitalSignResponse {
    private Long id;

    private Long patientId;
    private String patientName;

    private Long nurseId;
    private String nurseName;

    private Long departmentId;
    private String departmentName;

    private Long careNoteId;

    private String bloodPressure; // BP

    private Integer heartRate; // HR

    private Double temperature; //Temp

    private Integer spo2; // SpO2

    private String note;

    private LocalDate createdDate;
}
