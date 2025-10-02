package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.constants.Permission;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRoleId implements Serializable {
    private Long userId;
    private Long roleId;
    @Enumerated(EnumType.STRING)
    private Permission permission;
}

