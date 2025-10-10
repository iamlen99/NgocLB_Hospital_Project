package com.ra.base_spring_boot.dto.req;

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

    private Long patientId;

    private Long nurseId;

    private String title;

    private String description;

    private String severity;
}
