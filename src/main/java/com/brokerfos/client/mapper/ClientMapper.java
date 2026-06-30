package com.brokerfos.client.mapper;

import com.brokerfos.client.dto.ClientResponse;
import com.brokerfos.client.dto.CreateClientRequest;
import com.brokerfos.client.entity.Client;

public class ClientMapper {

    public static Client toEntity(CreateClientRequest request) {
        return Client.builder()
                .clientType(request.getClientType())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .companyName(request.getCompanyName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .alternatePhone(request.getAlternatePhone())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .notes(request.getNotes())
                .build();
    }

    public static ClientResponse toResponse(Client client) {
        return ClientResponse.builder()
                .id(client.getId())
                .clientType(client.getClientType())
                .firstName(client.getFirstName())
                .lastName(client.getLastName())
                .companyName(client.getCompanyName())
                .email(client.getEmail())
                .phone(client.getPhone())
                .isActive(client.getIsActive())
                .build();
    }
}