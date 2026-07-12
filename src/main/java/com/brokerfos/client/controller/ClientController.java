package com.brokerfos.client.controller;

import com.brokerfos.client.dto.ClientResponse;
import com.brokerfos.client.dto.CreateClientRequest;
import com.brokerfos.client.service.ClientService;
import com.brokerfos.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ApiResponse<ClientResponse>> createClient(
            @Valid @RequestBody CreateClientRequest request) {

        ClientResponse response = clientService.createClient(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Client created successfully",
                        response
                ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientResponse>> getClient(
            @PathVariable UUID id) {

        ClientResponse response = clientService.getClientById(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Client retrieved successfully",
                        response
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClientResponse>>> getAllClients() {

        List<ClientResponse> response = clientService.getAllClients();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Clients retrieved successfully",
                        response
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteClient(
            @PathVariable UUID id) {

        clientService.deleteClient(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Client deleted successfully",
                        null
                )
        );
    }
}