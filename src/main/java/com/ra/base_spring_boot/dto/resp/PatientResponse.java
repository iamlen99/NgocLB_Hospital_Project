package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientResponse {
    private String patientCode;

    private String fullName;

    private LocalDate dateOfBirth;

    private Boolean gender;

    private String address;

    private String phone;
}


