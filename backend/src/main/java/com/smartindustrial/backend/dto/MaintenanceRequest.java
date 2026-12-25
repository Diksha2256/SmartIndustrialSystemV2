package com.smartindustrial.backend.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record MaintenanceRequest(
        @NotNull Long assetId,
        @NotBlank @Size(max = 150) String title,
        @NotNull @FutureOrPresent LocalDate scheduledDate
) {
}