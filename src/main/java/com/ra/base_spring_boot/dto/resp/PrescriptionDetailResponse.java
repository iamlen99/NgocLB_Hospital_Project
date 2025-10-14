package com.ra.base_spring_boot.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PrescriptionDetailResponse {
    private Long id;

    private String drugCode;

    private String drugName;

    private String dosage;

    private String frequency;

    private String duration;
}
