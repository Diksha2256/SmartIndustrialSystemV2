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
public class ProductionService {

    private final ProductionOrderRepository repository;
    private final AssetRepository assetRepository;

    public ProductionService(ProductionOrderRepository repository, AssetRepository assetRepository) {
        this.repository = repository;
        this.assetRepository = assetRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductionOrderResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ProductionOrderResponse create(ProductionOrderRequest request) {
        if (repository.existsByOrderNumber(request.orderNumber())) {
            throw new DuplicateResourceException("Order number already exists");
        }
        Asset asset = assetRepository.findById(request.assetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        requireActive(asset);
        return toResponse(repository.save(new ProductionOrder(request.orderNumber(),
                request.productName(), asset, request.targetQuantity())));
    }

    public ProductionOrderResponse updateProgress(Long id, ProgressRequest request) {
        ProductionOrder order = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if (order.getStatus() == OrderStatus.COMPLETED) {
            throw new BusinessRuleException("A completed order cannot be changed");
        }
        if (request.producedQuantity() > order.getTargetQuantity()) {
            throw new BusinessRuleException("Produced quantity cannot exceed the target");
        }
        requireActive(order.getAsset());
        order.recordProgress(request.producedQuantity());
        return toResponse(order);
    }

    private void requireActive(Asset asset) {
        if (asset.getStatus() != AssetStatus.ACTIVE) {
            throw new BusinessRuleException("The machine is not active");
        }
    }

    private ProductionOrderResponse toResponse(ProductionOrder o) {
        return new ProductionOrderResponse(o.getId(), o.getOrderNumber(), o.getProductName(),
                o.getAsset().getId(), o.getAsset().getMachineName(), o.getTargetQuantity(),
                o.getProducedQuantity(), o.getTargetQuantity() - o.getProducedQuantity(),
                o.getStatus());
    }
}