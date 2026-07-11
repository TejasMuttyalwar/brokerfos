package com.brokerfos.firm.repository;

import com.brokerfos.firm.entity.Firm;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FirmRepository extends JpaRepository<Firm, UUID> {

    Optional<Firm> findByOwnerId(UUID ownerId);

    Optional<Firm> findByIdAndIsActiveTrue(UUID firmId);

    boolean existsByOwnerId(UUID ownerId);
}