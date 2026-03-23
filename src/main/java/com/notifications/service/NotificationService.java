package com.notifications.service;

import com.notifications.dto.NotificationResponse;
import java.util.List;

public interface NotificationService {

    NotificationResponse sendNotification(Long senderId, Long receiverId, String message,String eventType);


    List<NotificationResponse> getNotifications(Long userId);
    List<NotificationResponse> getUnreadNotifications(Long userId);
    List<NotificationResponse> getReadNotifications(Long userId);
    NotificationResponse markAsRead(Long notificationId);
}

