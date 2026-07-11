package com.brokerfos.firm.mapper;

import com.brokerfos.auth.entity.User;
import com.brokerfos.firm.dto.CreateFirmRequest;
import com.brokerfos.firm.dto.FirmResponse;
import com.brokerfos.firm.dto.FirmUserResponse;
import com.brokerfos.firm.dto.UpdateFirmRequest;
import com.brokerfos.firm.entity.Firm;
import com.brokerfos.firm.entity.FirmUser;
import org.springframework.stereotype.Component;

@Component
public class FirmMapper {

    public Firm toEntity(CreateFirmRequest request, User owner) {
        return Firm.builder()
                .name(request.getName().trim())
                .legalName(trim(request.getLegalName()))
                .email(normalizeEmail(request.getEmail()))
                .phone(trim(request.getPhone()))
                .address(trim(request.getAddress()))
                .city(trim(request.getCity()))
                .state(trim(request.getState()))
                .country(defaultCountry(request.getCountry()))
                .taxIdentifier(trim(request.getTaxIdentifier()))
                .owner(owner)
                .isActive(true)
                .build();
    }

    public void updateEntity(Firm firm, UpdateFirmRequest request) {
        if (request.getName() != null) {
            firm.setName(request.getName().trim());
        }

        if (request.getLegalName() != null) {
            firm.setLegalName(trim(request.getLegalName()));
        }

        if (request.getEmail() != null) {
            firm.setEmail(normalizeEmail(request.getEmail()));
        }

        if (request.getPhone() != null) {
            firm.setPhone(trim(request.getPhone()));
        }

        if (request.getAddress() != null) {
            firm.setAddress(trim(request.getAddress()));
        }

        if (request.getCity() != null) {
            firm.setCity(trim(request.getCity()));
        }

        if (request.getState() != null) {
            firm.setState(trim(request.getState()));
        }

        if (request.getCountry() != null) {
            firm.setCountry(defaultCountry(request.getCountry()));
        }

        if (request.getTaxIdentifier() != null) {
            firm.setTaxIdentifier(trim(request.getTaxIdentifier()));
        }
    }

    public FirmResponse toResponse(Firm firm) {
        User owner = firm.getOwner();

        return FirmResponse.builder()
                .id(firm.getId())
                .name(firm.getName())
                .legalName(firm.getLegalName())
                .email(firm.getEmail())
                .phone(firm.getPhone())
                .address(firm.getAddress())
                .city(firm.getCity())
                .state(firm.getState())
                .country(firm.getCountry())
                .taxIdentifier(firm.getTaxIdentifier())
                .ownerId(owner.getId())
                .ownerName(owner.getFullName())
                .ownerEmail(owner.getEmail())
                .isActive(firm.getIsActive())
                .createdAt(firm.getCreatedAt())
                .updatedAt(firm.getUpdatedAt())
                .build();
    }

    public FirmUserResponse toUserResponse(FirmUser firmUser) {
        User user = firmUser.getUser();

        return FirmUserResponse.builder()
                .membershipId(firmUser.getId())
                .firmId(firmUser.getFirm().getId())
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .isActive(firmUser.getIsActive())
                .joinedAt(firmUser.getJoinedAt())
                .build();
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }

    private String defaultCountry(String country) {
        if (country == null || country.isBlank()) {
            return "India";
        }

        return country.trim();
    }
}