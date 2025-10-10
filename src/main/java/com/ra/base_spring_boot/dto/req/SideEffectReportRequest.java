package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.CareNote;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SideEffectReportRequest {
    private Long medicationOrderId;

    private Long careNoteId;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String severity;

    private String actionTaken;
}
