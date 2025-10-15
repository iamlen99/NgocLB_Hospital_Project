package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.User;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class VitalSignRequest {
    private Long id;

    private Long patientId;
    private String patientName;

    private Long nurseId;
    private String nurseName;

    private Long departmentId;
    private String departmentName;

    private String bloodPressure; // BP

    private Integer heartRate; // HR

    private Double temperature; //Temp

    private Integer spo2; // SpO2

    private String note;
}
