package com.smartindustrial.backend.service;

import com.smartindustrial.backend.dto.*;
import com.smartindustrial.backend.entity.*;
import com.smartindustrial.backend.exception.*;
import com.smartindustrial.backend.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MaintenanceService {

    private final MaintenanceRepository repository;
    private final AssetRepository assetRepository;

    public MaintenanceService(MaintenanceRepository repository, AssetRepository assetRepository) {
        this.repository = repository;
        this.assetRepository = assetRepository;
    }

    @Transactional(readOnly = true)
    public List<MaintenanceResponse> findAll(Long assetId) {
        var records = assetId == null ? repository.findAll() : repository.findByAssetId(assetId);
        return records.stream().map(this::toResponse).toList();
    }

    public MaintenanceResponse schedule(MaintenanceRequest request) {
        Asset asset = assetRepository.findById(request.assetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        MaintenanceRecord record = new MaintenanceRecord(asset, request.title(), request.scheduledDate());
        return toResponse(repository.save(record));
    }

    public MaintenanceResponse update(Long id, MaintenanceUpdateRequest request) {
        MaintenanceRecord record = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance record not found"));
        if (record.getStatus() == MaintenanceStatus.COMPLETED
                || record.getStatus() == MaintenanceStatus.CANCELLED) {
            throw new BusinessRuleException("A closed record cannot be changed");
        }
        if (request.status() == MaintenanceStatus.COMPLETED
                && (request.repairNotes() == null || request.repairNotes().isBlank())) {
            throw new BusinessRuleException("Repair notes are required to complete maintenance");
        }
        record.update(request.status(), request.repairNotes(), request.nextMaintenanceDate());
        updateAssetStatus(record);
        return toResponse(record);
    }

    private void updateAssetStatus(MaintenanceRecord record) {
        Asset asset = record.getAsset();
        if (record.getStatus() == MaintenanceStatus.IN_PROGRESS) {
            asset.setStatus(AssetStatus.UNDER_MAINTENANCE);
        } else if (asset.getStatus() == AssetStatus.UNDER_MAINTENANCE
                && !repository.existsByAssetIdAndStatusAndIdNot(
                        asset.getId(), MaintenanceStatus.IN_PROGRESS, record.getId())) {
            asset.setStatus(AssetStatus.ACTIVE);
        }
    }

    private MaintenanceResponse toResponse(MaintenanceRecord r) {
        return new MaintenanceResponse(r.getId(), r.getAsset().getId(), r.getAsset().getMachineName(),
                r.getTitle(), r.getScheduledDate(), r.getStatus(), r.getRepairNotes(),
                r.getCompletedDate(), r.getNextMaintenanceDate());
    }
}