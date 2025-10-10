package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.VitalSign;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientRequest {
    private Long id;

    private String patientCode;

    private String fullName;

    private LocalDate dateOfBirth;

    private Boolean gender;

    private String address;

    private String phone;

    private List<VitalSign> vitalSigns;
}
