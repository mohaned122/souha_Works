package com.elearning.Notification_Service.entity;

import lombok.Data;

@Data
public class PlatformEvent implements java.io.Serializable{
    private Long userId;
    private Long courseId;
    private String type;    // USER_CREATED, COURSE_CREATED, LOGIN_SUCCESS, ENROLLED, COURSE_DISMISSED
    private String message;
}

