package com.brokerfos.firm.service;

import com.brokerfos.firm.dto.*;

import java.util.List;
import java.util.UUID;

public interface FirmService {

    FirmResponse createFirm(CreateFirmRequest request);

    FirmResponse getMyFirm();

    FirmResponse updateFirm(UUID firmId, UpdateFirmRequest request);

    FirmUserResponse addUser(UUID firmId, AddFirmUserRequest request);

    List<FirmUserResponse> getFirmUsers(UUID firmId);
}