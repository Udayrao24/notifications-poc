package com.notifications.service;

import com.notifications.dto.NotificationResponse;
import com.notifications.entity.Notification;
import com.notifications.exception.ResourceNotFoundException;
import com.notifications.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private static final String TASK_ASSIGNED = "TASK_ASSIGNED";
    private static final String TASK_COMPLETED = "TASK_COMPLETED";
    private static final String TASK_DUE = "TASK_DUE";
    private static final String TASK_UPDATED = "TASK_UPDATED";

    private final NotificationRepository notificationRepository;

    // ========================= MAIN METHOD =========================
    @Override
    public NotificationResponse sendNotification(Long senderId,
                                                 Long receiverId,
                                                 String message,
                                                 String eventType) {

        validateIds(senderId, receiverId);

        if (eventType == null || eventType.isBlank()) {
            log.error("Event type is null or empty");
            throw new IllegalArgumentException("eventType must not be null or empty");
        }

        log.info("Sending notification | senderId={} receiverId={} eventType={} message={}",
                senderId, receiverId, eventType, message);

        String finalMessage = getFinalMessage(message, getDefaultMessage(eventType));

        Notification notification = createNotification(
                senderId,
                receiverId,
                finalMessage,
                eventType
        );

        return toResponse(notification);
    }

    // ========================= DEFAULT MESSAGE =========================
    private String getDefaultMessage(String eventType) {
        return switch (eventType) {
            case TASK_ASSIGNED -> "Task assigned to you";
            case TASK_COMPLETED -> "Task completed";
            case TASK_DUE -> "Task is due soon";
            case TASK_UPDATED -> "Task has been updated";
            default -> "New notification";
        };
    }

    // ========================= MESSAGE HANDLING =========================
    private String getFinalMessage(String inputMessage, String defaultMessage) {
        return (inputMessage == null || inputMessage.isBlank())
                ? defaultMessage
                : inputMessage;
    }

    // ========================= CREATE =========================
    private Notification createNotification(Long senderId,
                                            Long receiverId,
                                            String message,
                                            String eventType) {

        Notification notification = Notification.builder()
                .senderId(senderId)
                .receiverId(receiverId)
                .message(message)
                .eventType(eventType)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        Notification saved = notificationRepository.save(notification);

        log.info("Notification created | id={} eventType={} receiverId={}",
                saved.getId(), eventType, receiverId);

        return saved;
    }

    // ========================= VALIDATION =========================
    private void validateIds(Long senderId, Long receiverId) {

        if (senderId == null || receiverId == null) {
            log.error("Invalid input | senderId={} receiverId={}", senderId, receiverId);
            throw new IllegalArgumentException("senderId and receiverId must not be null");
        }

        // 🔥 Optional but very good validation
        if (senderId.equals(receiverId)) {
            log.error("Sender and receiver cannot be same | id={}", senderId);
            throw new IllegalArgumentException("senderId and receiverId cannot be same");
        }
    }

    private void validateUserId(Long userId) {
        if (userId == null) {
            log.error("UserId is null");
            throw new IllegalArgumentException("userId must not be null");
        }
    }

    // ========================= GET =========================
    @Override
    public List<NotificationResponse> getNotifications(Long userId) {
        validateUserId(userId);

        log.info("Fetching all notifications for userId={}", userId);

        return notificationRepository
                .findByReceiverIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<NotificationResponse> getUnreadNotifications(Long userId) {
        validateUserId(userId);

        log.info("Fetching unread notifications for userId={}", userId);

        return notificationRepository
                .findByReceiverIdAndIsReadFalseOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<NotificationResponse> getReadNotifications(Long userId) {
        validateUserId(userId);

        log.info("Fetching read notifications for userId={}", userId);

        return notificationRepository
                .findByReceiverIdAndIsReadTrueOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ========================= MARK READ =========================
    @Override
    public NotificationResponse markAsRead(Long notificationId) {

        if (notificationId == null) {
            log.error("NotificationId is null");
            throw new IllegalArgumentException("notificationId must not be null");
        }

        log.info("Marking notification as read | id={}", notificationId);

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Notification not found with id: " + notificationId));

        if (!notification.isRead()) {
            notification.setRead(true);
            notification = notificationRepository.save(notification);
            log.info("Notification marked as read | id={}", notificationId);
        } else {
            log.info("Notification already read | id={}", notificationId);
        }

        return toResponse(notification);
    }

    // ========================= MAPPER =========================
    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .senderId(n.getSenderId())
                .receiverId(n.getReceiverId())
                .message(n.getMessage())
                .eventType(n.getEventType())
                .isRead(n.isRead())
                .createdAt(n.getCreatedAt())
                .build();
    }
}