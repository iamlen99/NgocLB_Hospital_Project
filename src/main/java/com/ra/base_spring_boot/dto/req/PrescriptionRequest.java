package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.PrescriptionDetail;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PrescriptionRequest {
    private Long id;

    @NotNull(message = "Can't default visit encounter Id")
    private Long visitEncounterId;

    @NotNull(message = "Can't default visit doctor Id")
    private Long doctorId;

    private String note;

    private List<PrescriptionDetail> prescriptionDetailList;
}
