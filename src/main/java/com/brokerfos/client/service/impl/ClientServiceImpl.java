package com.brokerfos.client.service.impl;

import com.brokerfos.client.dto.ClientResponse;
import com.brokerfos.client.dto.CreateClientRequest;
import com.brokerfos.client.entity.Client;
import com.brokerfos.client.exception.ClientNotFoundException;
import com.brokerfos.client.mapper.ClientMapper;
import com.brokerfos.client.repository.ClientRepository;
import com.brokerfos.client.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public ClientResponse createClient(CreateClientRequest request) {
        Client client = ClientMapper.toEntity(request);
        client = clientRepository.save(client);
        return ClientMapper.toResponse(client);
    }

    @Override
    public ClientResponse getClientById(UUID id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ClientNotFoundException("Client not found with id: " + id));

        return ClientMapper.toResponse(client);
    }

    @Override
    public List<ClientResponse> getAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(ClientMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteClient(UUID id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ClientNotFoundException("Client not found with id: " + id));

        clientRepository.delete(client);
    }
}