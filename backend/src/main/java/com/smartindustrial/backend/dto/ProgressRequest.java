package com.smartindustrial.backend.dto;

import jakarta.validation.constraints.*;

public record ProgressRequest(@NotNull @PositiveOrZero Integer producedQuantity) {
}