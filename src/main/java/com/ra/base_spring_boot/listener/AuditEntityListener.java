package com.ra.base_spring_boot.listener;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.services.IUserService;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AuditEntityListener
{
    private static IUserService userService;

    @Autowired
    public void setAuthService (IUserService userService){
        AuditEntityListener.userService = userService;
    }

    @PrePersist
    public void prePersist(BaseObject entity) {
        LocalDateTime now = LocalDateTime.now();
        entity.setCreatedDate(now);
        entity.setUpdatedDate(now);

        User currentUser = userService.getAuthenticatedUser().getUser();
        entity.setCreatedBy(currentUser);
        entity.setUpdatedBy(currentUser);
    }

    @PreUpdate
    public void preUpdate(BaseObject entity) {
        entity.setUpdatedDate(LocalDateTime.now());

        User currentUser = userService.getAuthenticatedUser().getUser();
        entity.setUpdatedBy(currentUser);
    }
}
