package com.brokerfos.firm.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class FirmUserResponse {

    private UUID membershipId;
    private UUID firmId;
    private UUID userId;
    private String fullName;
    private String email;
    private String phone;
    private Boolean isActive;
    private LocalDateTime joinedAt;
}