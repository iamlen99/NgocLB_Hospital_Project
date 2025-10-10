package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.constants.Permission;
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
public class UserRoleRequest
{
    @NotBlank(message = "Username cannot be null")
    private String userName;
    @NotNull(message = "Role name cannot be null")
    private RoleName roleName;
    @NotNull(message = "Permission cannot be null")
    private Permission permission;
}
