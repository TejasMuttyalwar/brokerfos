package com.brokerfos.auth.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class AuthUserResponse {

    private UUID id;
    private String fullName;
    private String email;
    private String phone;
    private Boolean isActive;
    private Boolean isEmailVerified;
    private LocalDateTime createdAt;
}