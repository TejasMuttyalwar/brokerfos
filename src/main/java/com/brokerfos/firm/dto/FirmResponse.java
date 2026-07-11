package com.brokerfos.firm.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class FirmResponse {

    private UUID id;
    private String name;
    private String legalName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String country;
    private String taxIdentifier;

    private UUID ownerId;
    private String ownerName;
    private String ownerEmail;

    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}