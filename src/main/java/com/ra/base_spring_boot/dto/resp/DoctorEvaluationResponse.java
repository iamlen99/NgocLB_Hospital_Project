package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.Doctor;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DoctorEvaluationResponse {
    private Long doctorId;
    private String doctorName;
    private int workQuality;
    private int punctuality;
    private int attitude;
    private String comment;
}
