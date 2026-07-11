package com.brokerfos.firm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFirmRequest {

    @NotBlank(message = "Firm name is required")
    @Size(max = 150, message = "Firm name cannot exceed 150 characters")
    private String name;

    @Size(max = 200, message = "Legal name cannot exceed 200 characters")
    private String legalName;

    @Email(message = "Enter a valid firm email")
    @Size(max = 150)
    private String email;

    @Size(max = 20)
    private String phone;

    @Size(max = 500)
    private String address;

    @Size(max = 100)
    private String city;

    @Size(max = 100)
    private String state;

    @Size(max = 100)
    private String country;

    @Size(max = 50)
    private String taxIdentifier;
}