package com.brokerfos.firm.repository;

import com.brokerfos.firm.entity.FirmUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FirmUserRepository extends JpaRepository<FirmUser, UUID> {

    Optional<FirmUser> findByUserId(UUID userId);

    Optional<FirmUser> findByUserIdAndIsActiveTrue(UUID userId);

    List<FirmUser> findAllByFirmIdAndIsActiveTrue(UUID firmId);

    boolean existsByUserId(UUID userId);

    boolean existsByFirmIdAndUserId(UUID firmId, UUID userId);
}