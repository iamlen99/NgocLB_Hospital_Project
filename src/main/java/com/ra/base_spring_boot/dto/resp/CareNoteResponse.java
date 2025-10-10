package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.VitalSign;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CareNoteResponse {
    private Long id;

    private Long patientId;
    private String patientName;

    private Long nurseId;
    private String nurseName;

    private Long departmentId;
    private String departmentName;

    private List<VitalSign> vitalSigns;

    private String note;

    private LocalDate date;
}
