package com.brokerfos.property.service;

import com.brokerfos.property.dto.CreatePropertyRequest;
import com.brokerfos.property.dto.PropertyResponse;
import com.brokerfos.property.dto.UpdatePropertyRequest;

import java.util.List;
import java.util.UUID;

public interface PropertyService {

    PropertyResponse createProperty(CreatePropertyRequest request);

    PropertyResponse getPropertyById(UUID id);

    List<PropertyResponse> getAllProperties();

    List<PropertyResponse> getPropertiesByCity(String city);

    PropertyResponse updateProperty(UUID id, UpdatePropertyRequest request);

    void deleteProperty(UUID id);
}