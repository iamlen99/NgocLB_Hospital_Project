package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DoctorReport {
    private Long totalDoctors;

    private Map<String, Long> byDepartment;

    private Map<String, Long> bySpecialization;
}



