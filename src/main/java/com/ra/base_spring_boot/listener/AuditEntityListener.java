package com.ra.base_spring_boot.listener;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.services.IAuthService;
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
    private static IAuthService authService;

    @Autowired
    public void setAuthService (IAuthService authService){
        AuditEntityListener.authService = authService;
    }

    @PrePersist
    public void prePersist(BaseObject entity) {
        LocalDateTime now = LocalDateTime.now();
        entity.setCreatedDate(now);
        entity.setUpdatedDate(now);

        User currentUser = authService.getCurrentUser();
        entity.setCreatedBy(currentUser);
        entity.setUpdatedBy(currentUser);
    }

    @PreUpdate
    public void preUpdate(BaseObject entity) {
        entity.setUpdatedDate(LocalDateTime.now());

        User currentUser = authService.getCurrentUser();
        entity.setUpdatedBy(currentUser);
    }
}
