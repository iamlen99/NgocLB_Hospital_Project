package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.resp.NotificationResponse;
import com.ra.base_spring_boot.model.Notification;
import org.springframework.data.domain.Page;

public interface NotificationService {
    Page<NotificationResponse> getAllNotifications(int page, int size);

    void markAsRead(Long notificationId);
}
