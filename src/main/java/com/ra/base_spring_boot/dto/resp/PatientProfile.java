package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.base.BaseObject;
import lombok.*;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientProfile
{
    private String patientCode;

    private String fullName;

    private LocalDate dateOfBirth;

    private Boolean gender;

    private String address;

    private String phone;

    private String avatar;

    private String insuranceNumber;

    private String emergencyContact;
}
