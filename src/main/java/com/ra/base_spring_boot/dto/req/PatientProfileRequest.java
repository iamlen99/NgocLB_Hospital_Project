package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientProfileRequest
{
    private Long userId;

    @NotBlank(message = "Full name cannot be blank")
    private String fullName;

    private LocalDate dateOfBirth;

    private Boolean gender;

    private String address;

    @Pattern(regexp = "^0[0-9]{9}$")
    private String phone;

    private MultipartFile avatarFile;

    private String emergencyContact;
}
