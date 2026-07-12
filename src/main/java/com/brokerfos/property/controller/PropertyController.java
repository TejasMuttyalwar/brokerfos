package com.brokerfos.property.controller;

import com.brokerfos.common.response.ApiResponse;
import com.brokerfos.property.dto.CreatePropertyRequest;
import com.brokerfos.property.dto.PropertyResponse;
import com.brokerfos.property.dto.UpdatePropertyRequest;
import com.brokerfos.property.service.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    public ApiResponse<PropertyResponse> createProperty(
            @Valid @RequestBody CreatePropertyRequest request) {

        return ApiResponse.success(
                "Property created successfully",
                propertyService.createProperty(request)
        );
    }

    @GetMapping
    public ApiResponse<List<PropertyResponse>> getAllProperties() {

        return ApiResponse.success(
                "Properties fetched successfully",
                propertyService.getAllProperties()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<PropertyResponse> getPropertyById(
            @PathVariable UUID id) {

        return ApiResponse.success(
                "Property fetched successfully",
                propertyService.getPropertyById(id)
        );
    }

    @GetMapping("/city/{city}")
    public ApiResponse<List<PropertyResponse>> getPropertiesByCity(
            @PathVariable String city) {

        return ApiResponse.success(
                "Properties fetched successfully",
                propertyService.getPropertiesByCity(city)
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<PropertyResponse> updateProperty(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePropertyRequest request) {

        return ApiResponse.success(
                "Property updated successfully",
                propertyService.updateProperty(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteProperty(
            @PathVariable UUID id) {

        propertyService.deleteProperty(id);

        return ApiResponse.success(
                "Property deleted successfully",
                null
        );
    }
}