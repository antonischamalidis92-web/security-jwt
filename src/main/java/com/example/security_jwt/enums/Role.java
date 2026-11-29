package com.example.security_jwt.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.example.security_jwt.enums.Permission.*;

@RequiredArgsConstructor
public enum Role {
    TEACHER(
            Set.of(
                    TEACHER_READ,
                    TEACHER_CREATE,
                    TEACHER_UPDATE,
                    TEACHER_UPLOAD,
                    TEACHER_DELETE
            )
    ),
    STUDENT(Set.of(
            STUDENT_READ
    )
    );

    @Getter
    private final Set<Permission> permissions;

    public List<SimpleGrantedAuthority> getAuthorities() {
        var authorities = getPermissions()
                .stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toList());
        authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
        return authorities;
    }

}
