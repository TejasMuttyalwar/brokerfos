package com.brokerfos.auth.controller;

import com.brokerfos.auth.dto.ForgotPasswordRequest;
import com.brokerfos.auth.dto.ForgotPasswordResponse;
import com.brokerfos.auth.dto.ResetPasswordRequest;
import com.brokerfos.auth.dto.AuthUserResponse;
import com.brokerfos.auth.dto.LoginRequest;
import com.brokerfos.auth.dto.LoginResponse;
import com.brokerfos.auth.dto.RegisterRequest;
import com.brokerfos.auth.service.AuthService;
import com.brokerfos.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import com.brokerfos.auth.dto.RefreshTokenRequest;
import com.brokerfos.auth.dto.RefreshTokenResponse;
import com.brokerfos.auth.dto.LogoutRequest;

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

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ApiResponse.success("Login successful", response);
    }

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/me")
    public ApiResponse<AuthUserResponse> getMe(Authentication authentication) {
        String email = authentication.getName();

        AuthUserResponse response = authService.getMeByEmail(email);

        return ApiResponse.success("User profile fetched successfully", response);
    }

    @PostMapping("/refresh-token")
    public ApiResponse<RefreshTokenResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        RefreshTokenResponse response = authService.refreshToken(request);
        return ApiResponse.success("Access token refreshed successfully", response);
    }

    @PostMapping("/logout")
    public ApiResponse<String> logout(@Valid @RequestBody LogoutRequest request) {
        authService.logout(request);
        return ApiResponse.success("Logout successful", null);
    }

    @PostMapping("/forgot-password")
    public ApiResponse<ForgotPasswordResponse> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        ForgotPasswordResponse response = authService.forgotPassword(request);
        return ApiResponse.success("Password reset token generated successfully", response);
    }

    @PostMapping("/reset-password")
    public ApiResponse<String> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return ApiResponse.success("Password reset successfully", null);
    }
}
