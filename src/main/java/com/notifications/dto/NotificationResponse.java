package com.notifications.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class NotificationResponse {
    Long id;
    Long senderId;
    Long receiverId;
    String message;
    String eventType;
    @JsonProperty("isRead")
    boolean isRead;
    LocalDateTime createdAt;
}


