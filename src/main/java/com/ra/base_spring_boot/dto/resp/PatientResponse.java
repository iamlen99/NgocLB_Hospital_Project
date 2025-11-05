package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientResponse {
    private Long id;

    private String patientCode;

    private String fullName;

    private LocalDate dateOfBirth;

    private String gender;

    private String address;

    private String phone;
}


