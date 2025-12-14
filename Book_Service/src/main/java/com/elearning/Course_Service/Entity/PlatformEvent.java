package com.elearning.Course_Service.Entity;

import lombok.Data;

@Data
public class PlatformEvent {
    private Long userId;
    private Long courseId;
    private String type;    // USER_CREATED, COURSE_CREATED, LOGIN_SUCCESS, ENROLLED, COURSE_DISMISSED
    private String message;
}