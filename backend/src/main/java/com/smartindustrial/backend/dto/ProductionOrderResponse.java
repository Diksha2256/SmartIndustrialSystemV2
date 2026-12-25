package com.smartindustrial.backend.dto;

import com.smartindustrial.backend.entity.OrderStatus;

public record ProductionOrderResponse(Long id, String orderNumber, String productName,
        Long assetId, String machineName, int targetQuantity, int producedQuantity,
        int pendingQuantity, OrderStatus status) {
}