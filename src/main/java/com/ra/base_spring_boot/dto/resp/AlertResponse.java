package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.constants.SideEffectSeverity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AlertResponse {
    private Long id;

    private Long patientId;
    private String patientName;

    private Long nurseId;
    private String nurseName;

    private Long departmentId;
    private String departmentName;

    private String title;

    private String description;

    private String severity;

    private Long createdBy;

    private LocalDateTime createdDate;
}
