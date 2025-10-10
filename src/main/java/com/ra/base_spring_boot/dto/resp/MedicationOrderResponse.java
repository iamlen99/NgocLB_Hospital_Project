package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.Department;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Drug;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.constants.MedicationOrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MedicationOrderResponse {
    private Long id;

    private Long departmentId;
    private String departmentName;

    private Long patientId;
    private String patientName;

    private Long doctorId;
    private String doctorName;

    private Long nurseId;
    private String nurseName;

    private List<Drug> drugList;

    private String status;

    private Long createdId;

    private LocalDateTime createdDate;
}
