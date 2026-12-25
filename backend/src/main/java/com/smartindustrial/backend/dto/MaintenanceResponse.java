package com.smartindustrial.backend.dto;

import com.smartindustrial.backend.entity.MaintenanceStatus;
import java.time.LocalDate;

public record MaintenanceResponse(Long id, Long assetId, String machineName, String title,
        LocalDate scheduledDate, MaintenanceStatus status, String repairNotes,
        LocalDate completedDate, LocalDate nextMaintenanceDate) {
}