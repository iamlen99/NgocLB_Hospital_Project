package com.ra.base_spring_boot.audit;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.services.UserService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class AuditAwareImpl implements AuditorAware<User>
{
    private final UserService userService;

    @Autowired
    public AuditAwareImpl(UserService userService)
    {
        this.userService = userService;
    }

    @Override
    @NonNull
    public Optional<User> getCurrentAuditor() {
        try {
            return Optional.ofNullable(userService.getAuthenticatedUser().getUser());
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
