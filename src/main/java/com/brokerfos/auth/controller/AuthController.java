package com.brokerfos.auth.controller;

import com.brokerfos.auth.dto.AuthUserResponse;
import com.brokerfos.auth.dto.RegisterRequest;
import com.brokerfos.auth.service.AuthService;
import com.brokerfos.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<AuthUserResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthUserResponse response = authService.register(request);
        return ApiResponse.success("User registered successfully", response);
    }
}