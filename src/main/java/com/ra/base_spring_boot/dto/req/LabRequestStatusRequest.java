package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LabRequestStatusRequest {
    @NotNull(message = "department id can't be null")
    private Long departmentId;
    @Pattern(regexp = "PENDING|IN_PROGRESS|COMPLETED|CANCELLED|COLLECTED|TRANSFERRED", message = "Lab request status only get: PENDING,IN_PROGRESS,COMPLETED,CANCELLED,COLLECTED,TRANSFERRED")
    private String status;
}
