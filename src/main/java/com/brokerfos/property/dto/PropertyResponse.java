package com.brokerfos.property.dto;

import com.brokerfos.property.enums.AreaUnit;
import com.brokerfos.property.enums.PropertyPurpose;
import com.brokerfos.property.enums.PropertyStatus;
import com.brokerfos.property.enums.PropertyType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyResponse {

    private UUID id;
    private UUID ownerClientId;

    private String title;

    private PropertyType propertyType;
    private PropertyPurpose propertyPurpose;
    private PropertyStatus propertyStatus;

    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;

    private BigDecimal expectedPrice;
    private BigDecimal expectedRent;
    private BigDecimal maintenance;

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

    private Boolean active;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}