package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MedicalRecordAccessUpdate {
    private List<Long> userIdList;
    @Pattern(regexp = "PENDING|GIVEN|SKIPPED|REPORTED", message = "Status only get: PENDING, GIVEN, SKIPPED, REPORTED")
    private String medicalRecordStatus;
}
