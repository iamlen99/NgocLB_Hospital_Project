package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.VitalSign;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotBlank(message = "Can't default patient Code")
    private String patientCode;

    @NotBlank(message = "Can't default ")
    private String fullName;

    @NotBlank
    private LocalDate dateOfBirth;

    @NotNull(message = "0 for male and 1 for female")
    private Boolean gender;

    private String address;

    private String phone;

    private List<VitalSign> vitalSigns;
}
