package com.smartindustrial.backend.repository;

import com.smartindustrial.backend.entity.ProductionOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartindustrial.backend.entity.OrderStatus;
import org.springframework.data.jpa.repository.Query;

public interface ProductionOrderRepository extends JpaRepository<ProductionOrder, Long> {
    boolean existsByOrderNumber(String orderNumber);
        long countByStatus(OrderStatus status);

    @Query("select coalesce(sum(o.targetQuantity), 0) from ProductionOrder o")
    long totalTarget();

    @Query("select coalesce(sum(o.producedQuantity), 0) from ProductionOrder o")
    long totalProduced();
}