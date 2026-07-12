package com.brokerfos.property.service.impl;

import com.brokerfos.property.dto.CreatePropertyRequest;
import com.brokerfos.property.dto.PropertyResponse;
import com.brokerfos.property.dto.UpdatePropertyRequest;
import com.brokerfos.property.entity.Property;
import com.brokerfos.property.exception.PropertyNotFoundException;
import com.brokerfos.property.mapper.PropertyMapper;
import com.brokerfos.property.repository.PropertyRepository;
import com.brokerfos.property.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;

    @Override
    public PropertyResponse createProperty(CreatePropertyRequest request) {

        Property property = PropertyMapper.toEntity(request);

        property = propertyRepository.save(property);

        return PropertyMapper.toResponse(property);
    }

    @Override
    public PropertyResponse getPropertyById(UUID id) {

        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new PropertyNotFoundException("Property not found with id: " + id));

        return PropertyMapper.toResponse(property);
    }

    @Override
    public List<PropertyResponse> getAllProperties() {

        return propertyRepository.findByActiveTrue()
                .stream()
                .map(PropertyMapper::toResponse)
                .toList();
    }

    @Override
    public List<PropertyResponse> getPropertiesByCity(String city) {

        return propertyRepository.findByCityIgnoreCaseAndActiveTrue(city)
                .stream()
                .map(PropertyMapper::toResponse)
                .toList();
    }

    @Override
    public PropertyResponse updateProperty(UUID id, UpdatePropertyRequest request) {

        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new PropertyNotFoundException("Property not found with id: " + id));

        property.setOwnerClientId(request.getOwnerClientId());
        property.setTitle(request.getTitle());
        property.setPropertyType(request.getPropertyType());
        property.setPropertyPurpose(request.getPropertyPurpose());
        property.setPropertyStatus(request.getPropertyStatus());
        property.setAddress(request.getAddress());
        property.setCity(request.getCity());
        property.setState(request.getState());
        property.setPostalCode(request.getPostalCode());
        property.setCountry(request.getCountry());
        property.setExpectedPrice(request.getExpectedPrice());
        property.setExpectedRent(request.getExpectedRent());
        property.setMaintenance(request.getMaintenance());
        property.setArea(request.getArea());
        property.setAreaUnit(request.getAreaUnit());
        property.setBedrooms(request.getBedrooms());
        property.setBathrooms(request.getBathrooms());
        property.setParking(request.getParking());
        property.setFloor(request.getFloor());
        property.setTotalFloors(request.getTotalFloors());
        property.setPropertyAge(request.getPropertyAge());
        property.setNegotiable(request.getNegotiable());
        property.setDescription(request.getDescription());

        property = propertyRepository.save(property);

        return PropertyMapper.toResponse(property);
    }

    @Override
    public void deleteProperty(UUID id) {

        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new PropertyNotFoundException("Property not found with id: " + id));

        property.setActive(false);

        propertyRepository.save(property);
    }
}