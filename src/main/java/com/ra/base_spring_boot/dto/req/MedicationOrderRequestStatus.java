package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MedicationOrderRequestStatus {
    @Pattern(regexp = "PENDING|GIVEN|SKIPPED|REPORTED", message = "Status only get: PENDING, GIVEN, SKIPPED, REPORTED")
    private String status;
}
