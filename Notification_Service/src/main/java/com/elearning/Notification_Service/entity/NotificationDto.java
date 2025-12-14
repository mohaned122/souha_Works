package com.elearning.Notification_Service.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationDto {
    private Long id;
    private Long userId;
    private String message;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime readAt;
}