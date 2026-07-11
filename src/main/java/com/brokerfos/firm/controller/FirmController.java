package com.brokerfos.firm.controller;

import com.brokerfos.common.response.ApiResponse;
import com.brokerfos.firm.dto.*;
import com.brokerfos.firm.service.FirmService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/firms")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class FirmController {
    private final FirmService firmService;

    @PostMapping
    public ResponseEntity<ApiResponse<FirmResponse>> createFirm(
            @Valid @RequestBody CreateFirmRequest request
    ) {
        FirmResponse response = firmService.createFirm(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Firm created successfully",
                        response
                ));
    }

    @GetMapping("/me")
    public ApiResponse<FirmResponse> getMyFirm() {
        FirmResponse response = firmService.getMyFirm();

        return ApiResponse.success(
                "Firm fetched successfully",
                response
        );
    }

    @PutMapping("/{firmId}")
    public ApiResponse<FirmResponse> updateFirm(
            @PathVariable UUID firmId,
            @Valid @RequestBody UpdateFirmRequest request
    ) {
        FirmResponse response =
                firmService.updateFirm(firmId, request);

        return ApiResponse.success(
                "Firm updated successfully",
                response
        );
    }

    @PostMapping("/{firmId}/users")
    public ResponseEntity<ApiResponse<FirmUserResponse>> addFirmUser(
            @PathVariable UUID firmId,
            @Valid @RequestBody AddFirmUserRequest request
    ) {
        FirmUserResponse response =
                firmService.addUser(firmId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "User added to firm successfully",
                        response
                ));
    }

    @GetMapping("/{firmId}/users")
    public ApiResponse<List<FirmUserResponse>> getFirmUsers(
            @PathVariable UUID firmId
    ) {
        List<FirmUserResponse> response =
                firmService.getFirmUsers(firmId);

        return ApiResponse.success(
                "Firm users fetched successfully",
                response
        );
    }
}