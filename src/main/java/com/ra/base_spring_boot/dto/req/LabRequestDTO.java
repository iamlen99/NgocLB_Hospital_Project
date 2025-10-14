package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabRequestDTO {
    @NotNull(message = "Visit Encounter Id cannot be null")
    private Long visitId;

    @NotNull(message = "Lab test Id cannot be null")
    private Long testId;
}
