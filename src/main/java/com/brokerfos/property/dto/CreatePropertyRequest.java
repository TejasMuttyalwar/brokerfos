package com.brokerfos.property.dto;

import com.brokerfos.property.enums.AreaUnit;
import com.brokerfos.property.enums.PropertyPurpose;
import com.brokerfos.property.enums.PropertyStatus;
import com.brokerfos.property.enums.PropertyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePropertyRequest {

    private UUID ownerClientId;

    @NotBlank(message = "Property title is required")
    private String title;

    @NotNull(message = "Property type is required")
    private PropertyType propertyType;

    @NotNull(message = "Property purpose is required")
    private PropertyPurpose propertyPurpose;

    @Builder.Default
    private PropertyStatus propertyStatus = PropertyStatus.AVAILABLE;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    private String postalCode;

    @NotBlank(message = "Country is required")
    private String country;

    @PositiveOrZero
    private BigDecimal expectedPrice;

    @PositiveOrZero
    private BigDecimal expectedRent;

    @PositiveOrZero
    private BigDecimal maintenance;

    @PositiveOrZero
    private BigDecimal area;

    private AreaUnit areaUnit;

    private Integer bedrooms;

    private Integer bathrooms;

    private Integer parking;

    private Integer floor;

    private Integer totalFloors;

    private Integer propertyAge;

    private Boolean negotiable;

    private String description;
}