package com.brokerfos.property.mapper;

import com.brokerfos.property.dto.CreatePropertyRequest;
import com.brokerfos.property.dto.PropertyResponse;
import com.brokerfos.property.entity.Property;

public class PropertyMapper {

    private PropertyMapper() {
    }

    public static Property toEntity(CreatePropertyRequest request) {

        return Property.builder()
                .ownerClientId(request.getOwnerClientId())
                .title(request.getTitle())
                .propertyType(request.getPropertyType())
                .propertyPurpose(request.getPropertyPurpose())
                .propertyStatus(request.getPropertyStatus())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .postalCode(request.getPostalCode())
                .country(request.getCountry())
                .expectedPrice(request.getExpectedPrice())
                .expectedRent(request.getExpectedRent())
                .maintenance(request.getMaintenance())
                .area(request.getArea())
                .areaUnit(request.getAreaUnit())
                .bedrooms(request.getBedrooms())
                .bathrooms(request.getBathrooms())
                .parking(request.getParking())
                .floor(request.getFloor())
                .totalFloors(request.getTotalFloors())
                .propertyAge(request.getPropertyAge())
                .negotiable(request.getNegotiable())
                .description(request.getDescription())
                .build();
    }

    public static PropertyResponse toResponse(Property property) {

        return PropertyResponse.builder()
                .id(property.getId())
                .ownerClientId(property.getOwnerClientId())
                .title(property.getTitle())
                .propertyType(property.getPropertyType())
                .propertyPurpose(property.getPropertyPurpose())
                .propertyStatus(property.getPropertyStatus())
                .address(property.getAddress())
                .city(property.getCity())
                .state(property.getState())
                .postalCode(property.getPostalCode())
                .country(property.getCountry())
                .expectedPrice(property.getExpectedPrice())
                .expectedRent(property.getExpectedRent())
                .maintenance(property.getMaintenance())
                .area(property.getArea())
                .areaUnit(property.getAreaUnit())
                .bedrooms(property.getBedrooms())
                .bathrooms(property.getBathrooms())
                .parking(property.getParking())
                .floor(property.getFloor())
                .totalFloors(property.getTotalFloors())
                .propertyAge(property.getPropertyAge())
                .negotiable(property.getNegotiable())
                .description(property.getDescription())
                .active(property.getActive())
                .createdAt(property.getCreatedAt())
                .updatedAt(property.getUpdatedAt())
                .build();
    }
}