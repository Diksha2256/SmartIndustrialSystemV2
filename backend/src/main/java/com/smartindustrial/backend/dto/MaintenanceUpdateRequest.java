package com.smartindustrial.backend.dto;

import com.smartindustrial.backend.entity.MaintenanceStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record MaintenanceUpdateRequest(
        @NotNull MaintenanceStatus status,
        @Size(max = 1000) String repairNotes,
        @Future LocalDate nextMaintenanceDate
) {
}