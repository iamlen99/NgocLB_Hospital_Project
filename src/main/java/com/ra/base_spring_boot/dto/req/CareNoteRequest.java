package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.VitalSign;
import jakarta.validation.constraints.NotNull;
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
    @NotNull(message = "Must enter the patient id")
    private Long patientId;

    @NotNull(message = "Must enter the nurse id")
    private Long nurseId;

    @NotNull(message = "Must enter the department id")
    private Long departmentId;

    private List<VitalSign> vitalSigns;

    private String note;
}
