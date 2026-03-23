package com.notifications.controller;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.notifications.dto.NotificationResponse;
import com.notifications.exception.ResourceNotFoundException;
import com.notifications.service.NotificationService;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(NotificationController.class)
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NotificationService notificationService;

    @Test
    void getNotificationsReturnsUserNotifications() throws Exception {
        NotificationResponse response = NotificationResponse.builder()
                .id(11L)
                .senderId(1L)
                .receiverId(2L)
                .message("Task assigned to you")
                .eventType("TASK_ASSIGNED")
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        when(notificationService.getNotifications(eq(2L))).thenReturn(List.of(response));

        mockMvc.perform(get("/notifications/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].receiverId").value(2))
                .andExpect(jsonPath("$[0].eventType").value("TASK_ASSIGNED"));

        verify(notificationService).getNotifications(2L);
    }

    @Test
    void markAsReadReturnsNotFoundWhenNotificationMissing() throws Exception {
        when(notificationService.markAsRead(eq(1000L)))
                .thenThrow(new ResourceNotFoundException("Notification not found with id: 1000"));

        mockMvc.perform(put("/notifications/1000/read"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Notification not found with id: 1000"));

        verify(notificationService).markAsRead(1000L);
    }
}

