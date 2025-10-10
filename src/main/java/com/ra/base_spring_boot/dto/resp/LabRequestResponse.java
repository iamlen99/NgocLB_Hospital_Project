package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.LabTest;
import com.ra.base_spring_boot.model.VisitEncounter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LabRequestResponse {
    private Long id;

    private Long visitEncounterId;
    private LocalDateTime visitDate;

    private Long labTestId;
    private String labTestName;

    private Long departmentId;
    private String departmentName;

    private Long doctorId;
    private String doctorName;

    private String status;

    private LocalDateTime requestedDate;
}
