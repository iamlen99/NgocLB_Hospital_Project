package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AlertRequest {
    private Long id;

    @NotNull(message = "Must enter the patient id")
    private Long patientId;

    @NotNull(message = "Must enter the nurse id")
    private Long nurseId;

    private String title;

    private String description;

    private String severity;
}
