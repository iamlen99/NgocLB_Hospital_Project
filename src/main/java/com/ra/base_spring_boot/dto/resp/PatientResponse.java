package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.VitalSign;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    private List<VitalSign> vitalSigns;
}


