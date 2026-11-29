package com.example.security_jwt.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Permission {
    TEACHER_READ("teacher:read"),
    TEACHER_CREATE("teacher:create"),
    TEACHER_UPDATE("teacher:update"),
    TEACHER_UPLOAD("teacher:upload"),
    TEACHER_DELETE("teacher:delete"),
    STUDENT_READ("student:read");

    @Getter
    private final String permission;
}
