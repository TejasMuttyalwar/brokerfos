package com.brokerfos.client.entity;

import com.brokerfos.client.enums.ClientType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID firmId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClientType clientType;

    private String firstName;

    private String lastName;

    private String companyName;

    private String email;

    @Column(nullable = false)
    private String phone;

    private String alternatePhone;

    private String address;

    private String city;

    private String state;

    private String country;

    private String notes;

    @Builder.Default
    private Boolean isActive = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}