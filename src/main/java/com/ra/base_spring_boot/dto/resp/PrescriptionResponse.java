package com.ra.base_spring_boot.dto.resp;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PrescriptionResponse
{
    private Long id;

    private String drugCode;

    private String drugName;

    private String dosage;

    private String frequency;

    private String duration;

    private String note;
}
