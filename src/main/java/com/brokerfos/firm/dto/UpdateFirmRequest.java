package com.brokerfos.firm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFirmRequest {

    @Size(min = 1, max = 150)
    private String name;

    @Size(max = 200)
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