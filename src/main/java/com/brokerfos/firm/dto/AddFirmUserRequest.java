package com.brokerfos.firm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddFirmUserRequest {

    @NotBlank(message = "User email is required")
    @Email(message = "Enter a valid user email")
    private String email;
}