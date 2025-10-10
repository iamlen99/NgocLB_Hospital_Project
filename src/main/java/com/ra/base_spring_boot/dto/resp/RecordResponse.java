package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RecordResponse {
    private Long id;

    private String patientName;

    private String doctorName;

    private String departmentName;

    private String text;

    private MedicalRecordStatus status;
}


