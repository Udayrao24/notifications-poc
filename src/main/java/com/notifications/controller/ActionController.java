package com.notifications.controller;

import com.notifications.dto.ActionRequest;
import com.notifications.dto.NotificationResponse;
import com.notifications.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/actions")
@RequiredArgsConstructor
@Slf4j
public class ActionController {

    private final NotificationService notificationService;

    @PostMapping("/notify")
    public ResponseEntity<NotificationResponse> sendNotification(
            @Valid @RequestBody ActionRequest request) {

        log.info("Notification API called | senderId={} receiverId={} eventType={} message={}",
                request.getSenderId(),
                request.getReceiverId(),
                request.getEventType(),
                request.getMessage());

        NotificationResponse response = notificationService.sendNotification(
                request.getSenderId(),
                request.getReceiverId(),
                request.getMessage(),
                request.getEventType()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}


