package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MedicalRecordRequest {
    @NotNull(message = "Patient Id cannot be null")
    private Long patientId;

    @NotNull(message = "Doctor Id cannot be null")
    private Long doctorId;

    @NotNull(message = "Department Id cannot be null")
    private Long departmentId;

    private String text;
}
