package com.brokerfos.firm.service;

import com.brokerfos.auth.entity.User;
import com.brokerfos.auth.repository.UserRepository;
import com.brokerfos.auth.security.CurrentUserProvider;
import com.brokerfos.firm.dto.*;
import com.brokerfos.firm.entity.Firm;
import com.brokerfos.firm.entity.FirmUser;
import com.brokerfos.firm.exception.FirmMembershipConflictException;
import com.brokerfos.firm.exception.FirmNotFoundException;
import com.brokerfos.firm.exception.FirmUserNotFoundException;
import com.brokerfos.firm.mapper.FirmMapper;
import com.brokerfos.firm.repository.FirmRepository;
import com.brokerfos.firm.repository.FirmUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FirmServiceImpl implements FirmService {

    private final FirmRepository firmRepository;
    private final FirmUserRepository firmUserRepository;
    private final UserRepository userRepository;
    private final CurrentUserProvider currentUserProvider;
    private final FirmMapper firmMapper;

    @Override
    @Transactional
    public FirmResponse createFirm(CreateFirmRequest request) {
        User currentUser = currentUserProvider.getCurrentUser();

        if (firmUserRepository.existsByUserId(currentUser.getId())) {
            throw new FirmMembershipConflictException(
                    "You already belong to a firm"
            );
        }

        Firm firm = firmMapper.toEntity(request, currentUser);
        Firm savedFirm = firmRepository.save(firm);

        FirmUser ownerMembership = FirmUser.builder()
                .firm(savedFirm)
                .user(currentUser)
                .isActive(true)
                .build();

        firmUserRepository.save(ownerMembership);

        return firmMapper.toResponse(savedFirm);
    }

    @Override
    @Transactional(readOnly = true)
    public FirmResponse getMyFirm() {
        User currentUser = currentUserProvider.getCurrentUser();

        FirmUser membership = firmUserRepository
                .findByUserIdAndIsActiveTrue(currentUser.getId())
                .orElseThrow(() -> new FirmNotFoundException(
                        "You do not belong to an active firm"
                ));

        Firm firm = membership.getFirm();

        if (!Boolean.TRUE.equals(firm.getIsActive())) {
            throw new FirmNotFoundException("Your firm is inactive");
        }

        return firmMapper.toResponse(firm);
    }

    @Override
    @Transactional
    public FirmResponse updateFirm(
            UUID firmId,
            UpdateFirmRequest request
    ) {
        User currentUser = currentUserProvider.getCurrentUser();
        Firm firm = findActiveFirm(firmId);

        verifyOwner(firm, currentUser);

        if (request.getName() != null && request.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Firm name cannot be blank"
            );
        }

        firmMapper.updateEntity(firm, request);
//        Firm updatedFirm = firmRepository.save(firm);
        Firm updatedFirm = firmRepository.saveAndFlush(firm);

        return firmMapper.toResponse(updatedFirm);
    }

    @Override
    @Transactional
    public FirmUserResponse addUser(
            UUID firmId,
            AddFirmUserRequest request
    ) {
        User currentUser = currentUserProvider.getCurrentUser();
        Firm firm = findActiveFirm(firmId);

        verifyOwner(firm, currentUser);

        User userToAdd = userRepository
                .findByEmail(request.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new FirmUserNotFoundException(
                        "No registered user found with this email"
                ));

        if (!Boolean.TRUE.equals(userToAdd.getIsActive())) {
            throw new FirmMembershipConflictException(
                    "Inactive user cannot be added to a firm"
            );
        }

        if (firmUserRepository.existsByUserId(userToAdd.getId())) {
            throw new FirmMembershipConflictException(
                    "User already belongs to a firm"
            );
        }

        FirmUser firmUser = FirmUser.builder()
                .firm(firm)
                .user(userToAdd)
                .isActive(true)
                .build();

        FirmUser savedFirmUser = firmUserRepository.save(firmUser);

        return firmMapper.toUserResponse(savedFirmUser);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FirmUserResponse> getFirmUsers(UUID firmId) {
        User currentUser = currentUserProvider.getCurrentUser();
        Firm firm = findActiveFirm(firmId);

        verifyOwner(firm, currentUser);

        return firmUserRepository
                .findAllByFirmIdAndIsActiveTrue(firmId)
                .stream()
                .map(firmMapper::toUserResponse)
                .toList();
    }

    private Firm findActiveFirm(UUID firmId) {
        return firmRepository.findByIdAndIsActiveTrue(firmId)
                .orElseThrow(() -> new FirmNotFoundException(
                        "Firm not found"
                ));
    }

    private void verifyOwner(Firm firm, User currentUser) {
        if (!firm.getOwner().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException(
                    "Only the firm owner can perform this operation"
            );
        }
    }
}