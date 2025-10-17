package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message = "Username cannot be blank")
    private String userName;
    @NotBlank(message = "Role name cannot be blank")
    private String roleName;
    @NotBlank(message = "Permission cannot be blank")
    private String permission;
}
