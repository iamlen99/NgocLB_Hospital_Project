package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.PrescriptionDetail;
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

    private Long visitEncounterId;

    private Long doctorId;

    private String note;

    private List<PrescriptionDetail> prescriptionDetailList;
}
