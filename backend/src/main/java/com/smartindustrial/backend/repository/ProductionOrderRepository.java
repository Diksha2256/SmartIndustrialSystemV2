package com.smartindustrial.backend.repository;

import com.smartindustrial.backend.entity.ProductionOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionOrderRepository extends JpaRepository<ProductionOrder, Long> {
    boolean existsByOrderNumber(String orderNumber);
}