package com.brokerfos.client.service;

import com.brokerfos.client.dto.ClientResponse;
import com.brokerfos.client.dto.CreateClientRequest;

import java.util.List;
import java.util.UUID;

public interface ClientService {

    ClientResponse createClient(CreateClientRequest request);

    ClientResponse getClientById(UUID id);

    List<ClientResponse> getAllClients();

    void deleteClient(UUID id);
}