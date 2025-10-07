package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientReport {
    private Long totalPatients;
    private Long patientsThisMonth;
    private Map<String, Long> byGender;
    private Map<String, Long> byAge;
}



