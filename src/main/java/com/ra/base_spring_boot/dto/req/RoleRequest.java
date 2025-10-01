package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.constants.RoleName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class RoleRequest
{
    @NotNull(message = "Role name can not be null")
    private RoleName roleName;
}
