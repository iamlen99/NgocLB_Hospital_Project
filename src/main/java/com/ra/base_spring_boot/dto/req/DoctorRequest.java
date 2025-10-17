package com.ra.base_spring_boot.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ra.base_spring_boot.model.constants.RoleName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DoctorRequest {
    @JsonIgnore
    private Long userId;
    private Long id;
    private String doctorName;
    @JsonIgnore
    private Long departmentId;
    private String departmentName;
    private String specialization;
    private String licenseNumber;
    private RoleName roleName;
}
