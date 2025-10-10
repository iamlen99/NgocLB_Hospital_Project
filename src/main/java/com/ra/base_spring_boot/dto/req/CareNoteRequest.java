package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.VitalSign;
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
public class CareNoteRequest {
    private Long patientId;

    private Long nurseId;

    private Long departmentId;

    private List<VitalSign> vitalSigns;

    private String note;
}
