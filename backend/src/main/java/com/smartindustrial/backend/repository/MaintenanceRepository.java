package com.smartindustrial.backend.repository;

import com.smartindustrial.backend.entity.MaintenanceRecord;
import com.smartindustrial.backend.entity.MaintenanceStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRecord, Long> {
    List<MaintenanceRecord> findByAssetId(Long assetId);
        long countByStatusIn(List<MaintenanceStatus> statuses);
    boolean existsByAssetIdAndStatusAndIdNot(Long assetId, MaintenanceStatus status, Long id);
}