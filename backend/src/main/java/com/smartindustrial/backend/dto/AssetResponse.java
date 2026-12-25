package com.smartindustrial.backend.dto;

import com.smartindustrial.backend.entity.AssetStatus;
import java.time.LocalDate;

public record AssetResponse(
        Long id,
        String assetCode,
        String machineName,
        String category,
        String location,
        LocalDate purchaseDate,
        AssetStatus status
) {
}