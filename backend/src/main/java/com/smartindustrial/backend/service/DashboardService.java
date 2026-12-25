package com.smartindustrial.backend.service;

import com.smartindustrial.backend.dto.DashboardResponse;
import com.smartindustrial.backend.entity.*;
import com.smartindustrial.backend.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final AssetRepository assets;
    private final MaintenanceRepository maintenance;
    private final ProductionOrderRepository orders;

    public DashboardService(AssetRepository assets, MaintenanceRepository maintenance,
                            ProductionOrderRepository orders) {
        this.assets = assets;
        this.maintenance = maintenance;
        this.orders = orders;
    }

    public DashboardResponse summary() {
        return new DashboardResponse(
                assets.count(),
                assets.countByStatus(AssetStatus.ACTIVE),
                assets.countByStatus(AssetStatus.INACTIVE),
                assets.countByStatus(AssetStatus.UNDER_MAINTENANCE),
                maintenance.countByStatusIn(
                        List.of(MaintenanceStatus.SCHEDULED, MaintenanceStatus.IN_PROGRESS)),
                orders.countByStatus(OrderStatus.PENDING),
                orders.countByStatus(OrderStatus.IN_PROGRESS),
                orders.countByStatus(OrderStatus.COMPLETED),
                orders.totalTarget(),
                orders.totalProduced());
    }
}