package com.brokerfos.property.repository;

import com.brokerfos.property.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface PropertyRepository extends JpaRepository<Property, UUID>,
        JpaSpecificationExecutor<Property> {

    List<Property> findByActiveTrue();

    List<Property> findByCityIgnoreCaseAndActiveTrue(String city);
}