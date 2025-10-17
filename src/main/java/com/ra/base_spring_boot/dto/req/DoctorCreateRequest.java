package com.ra.base_spring_boot.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ra.base_spring_boot.model.constants.RoleName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DoctorCreateRequest {
    private Long id;

    private Long userId;

    private Long departmentId;

    private String specialization;

    private String licenseNumber;

    private String roleName;
}
