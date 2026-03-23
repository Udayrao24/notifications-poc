//package com.notifications.controller;
//
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.notifications.dto.ActionRequest;
//import com.notifications.dto.NotificationResponse;
//import com.notifications.service.NotificationService;
//import java.time.LocalDateTime;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//@WebMvcTest(ActionController.class)
//class ActionControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private NotificationService notificationService;
//
//    @Test
//    void assignTaskCreatesNotification() throws Exception {
//        ActionRequest request = new ActionRequest();
//        request.setSenderId(10L);
//        request.setReceiverId(20L);
//
//        NotificationResponse response = NotificationResponse.builder()
//                .id(1L)
//                .senderId(10L)
//                .receiverId(20L)
//                .message("Task assigned to you")
//                .eventType("TASK_ASSIGNED")
//                .isRead(false)
//                .createdAt(LocalDateTime.now())
//                .build();
//
//        when(notificationService.assignTask(eq(10L), eq(20L))).thenReturn(response);
//
//        mockMvc.perform(post("/actions/assign-task")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.eventType").value("TASK_ASSIGNED"));
//
//        verify(notificationService).assignTask(10L, 20L);
//    }
//
//    @Test
//    void completeTaskCreatesNotification() throws Exception {
//        ActionRequest request = new ActionRequest();
//        request.setSenderId(12L);
//        request.setReceiverId(24L);
//
//        NotificationResponse response = NotificationResponse.builder()
//                .id(2L)
//                .senderId(12L)
//                .receiverId(24L)
//                .message("Task completed")
//                .eventType("TASK_COMPLETED")
//                .isRead(false)
//                .createdAt(LocalDateTime.now())
//                .build();
//
//        when(notificationService.completeTask(eq(12L), eq(24L))).thenReturn(response);
//
//        mockMvc.perform(post("/actions/complete-task")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.eventType").value("TASK_COMPLETED"));
//
//        verify(notificationService).completeTask(12L, 24L);
//    }
//}
//
