package com.smartindustrial.backend.dto;

public record DashboardResponse(long totalMachines, long activeMachines, long inactiveMachines,
        long underMaintenance, long pendingMaintenance, long pendingOrders,
        long inProgressOrders, long completedOrders, long totalTarget, long totalProduced) {
}