package com.ra.base_spring_boot.dto.req;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PrescriptionDetailRequest {
    private Long id;

    @NotNull(message = "Can't default prescription id")
    private Long prescriptionId;

    @NotNull(message = "Can't default drug id")
    private Long drugId;

    @Size(max = 50)
    private String dosage;

    @Size(max = 50)
    private String frequency;

    @Size(max = 50)
    private String duration;
}
