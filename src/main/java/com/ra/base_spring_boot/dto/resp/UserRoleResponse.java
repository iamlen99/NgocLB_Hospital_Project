package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.UserRoleId;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserRoleResponse
{
    private UserRoleId id;

    private String username;

    private String roleName;

    private String permission;
}
