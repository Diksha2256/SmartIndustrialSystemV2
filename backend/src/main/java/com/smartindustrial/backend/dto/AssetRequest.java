package com.smartindustrial.backend.dto;

import com.smartindustrial.backend.entity.AssetStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record AssetRequest(
        @NotBlank @Size(max = 30) String assetCode,
        @NotBlank @Size(max = 100) String machineName,
        @NotBlank @Size(max = 50) String category,
        @NotBlank @Size(max = 100) String location,
        @NotNull @PastOrPresent LocalDate purchaseDate,
        @NotNull AssetStatus status
) {
}