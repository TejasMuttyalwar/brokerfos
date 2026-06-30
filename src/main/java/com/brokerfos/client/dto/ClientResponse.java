package com.brokerfos.client.dto;

import com.brokerfos.client.enums.ClientType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ClientResponse {

    private UUID id;

    private ClientType clientType;

    private String firstName;

    private String lastName;

    private String companyName;

    private String email;

    private String phone;

    private Boolean isActive;
}