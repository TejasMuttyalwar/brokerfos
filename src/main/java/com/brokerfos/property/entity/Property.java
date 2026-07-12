package com.brokerfos.property.entity;

import com.brokerfos.property.enums.AreaUnit;
import com.brokerfos.property.enums.PropertyPurpose;
import com.brokerfos.property.enums.PropertyStatus;
import com.brokerfos.property.enums.PropertyType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "properties")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID firmId;

    private UUID ownerClientId;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PropertyType propertyType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PropertyPurpose propertyPurpose;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PropertyStatus propertyStatus;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    private String postalCode;

    @Column(nullable = false)
    private String country;

    @Column(precision = 15, scale = 2)
    private BigDecimal expectedPrice;

    @Column(precision = 15, scale = 2)
    private BigDecimal expectedRent;

    @Column(precision = 15, scale = 2)
    private BigDecimal maintenance;

    @Column(precision = 10, scale = 2)
    private BigDecimal area;

    @Enumerated(EnumType.STRING)
    private AreaUnit areaUnit;

    private Integer bedrooms;

    private Integer bathrooms;

    private Integer parking;

    private Integer floor;

    private Integer totalFloors;

    private Integer propertyAge;

    @Builder.Default
    private Boolean negotiable = false;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Builder.Default
    private Boolean active = true;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Builder.Default
    private LocalDateTime updatedAt = LocalDateTime.now();
}