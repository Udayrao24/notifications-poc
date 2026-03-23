package com.notifications.controller;

import com.notifications.dto.NotificationResponse;
import com.notifications.service.NotificationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<NotificationResponse>> getNotifications(@PathVariable Long userId) {
        log.info("Received notification fetch request for user {}", userId);
        List<NotificationResponse> notifications = notificationService.getNotifications(userId);
        return ResponseEntity.ok(notifications);
    }
    // ================= UNREAD =================
    @GetMapping("/{userId}/unread")
    public ResponseEntity<List<NotificationResponse>> getUnread(@PathVariable Long userId) {
        log.info("Fetching unread notifications for userId={}", userId);
        return ResponseEntity.ok(notificationService.getUnreadNotifications(userId));
    }

    // ================= READ =================
    @GetMapping("/{userId}/read")
    public ResponseEntity<List<NotificationResponse>> getRead(@PathVariable Long userId) {
        log.info("Fetching read notifications for userId={}", userId);
        return ResponseEntity.ok(notificationService.getReadNotifications(userId));
    }
    @PutMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(@PathVariable Long id) {
        log.info("Received mark-as-read request for notification {}", id);
        NotificationResponse notification = notificationService.markAsRead(id);
        return ResponseEntity.ok(notification);
    }
}

