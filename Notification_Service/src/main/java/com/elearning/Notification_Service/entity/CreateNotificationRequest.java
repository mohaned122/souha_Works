package com.elearning.Notification_Service.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateNotificationRequest {
    private Long userId;
    private String message;
}

