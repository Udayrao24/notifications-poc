package com.notifications.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ActionRequest {

    @NotNull(message = "senderId is required")
    private Long senderId;

    @NotNull(message = "receiverId is required")
    private Long receiverId;

    @NotNull(message = "eventType must not be null")
    private String eventType;   // ✅ NEW

    private String message;

}

