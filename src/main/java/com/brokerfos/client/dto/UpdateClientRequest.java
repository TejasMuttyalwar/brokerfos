package com.brokerfos.client.dto;

import com.brokerfos.client.enums.ClientType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateClientRequest {

    @NotNull
    private ClientType clientType;

    private String firstName;

    private String lastName;

    private String companyName;

    private String email;

    @NotBlank
    private String phone;

    private String alternatePhone;

    private String address;

    private String city;

    private String state;

    private String country;

    private String notes;
}