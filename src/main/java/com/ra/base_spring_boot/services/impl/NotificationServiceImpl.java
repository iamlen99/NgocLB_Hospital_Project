package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.NotificationResponse;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Notification;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.NotificationRepository;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.NotificationService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final IUserService userService;
    private final UserRoleValidator userRoleValidator;

    @Override
    public Page<NotificationResponse> getAllNotifications(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(currentUser)) {
            throw new HttpForbidden("You are not allowed to perform this action");
        }
        return notificationRepository.findByPatientIdOrderByCreatedAtDesc(currentUser.getId(), pageable)
                .map(notification -> new NotificationResponse(
                        notification.getId(),
                        notification.getTitle(),
                        notification.getMessage(),
                        notification.getType(),
                        notification.isRead(),
                        notification.getCreatedAt()
                ));
    }

    @Override
    public void markAsRead(Long  notificationId) {
        User currentUser = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(currentUser)) {
            throw new HttpForbidden("You are not allowed to perform this action");
        }

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new HttpNotFound("Notification not found"));

        if (!notification.getPatient().getId().equals(currentUser.getId())) {
            throw new HttpForbidden("This notification does not belong to you");
        }
        if(!notification.isRead()){
            notification.setRead(true);
            notificationRepository.save(notification);
        }
    }
}
