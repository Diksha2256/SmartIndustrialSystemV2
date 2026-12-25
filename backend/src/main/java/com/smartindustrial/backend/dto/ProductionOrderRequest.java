package com.smartindustrial.backend.dto;

import jakarta.validation.constraints.*;

public record ProductionOrderRequest(
        @NotBlank @Size(max = 30) String orderNumber,
        @NotBlank @Size(max = 100) String productName,
        @NotNull Long assetId,
        @NotNull @Positive Integer targetQuantity
) {
}