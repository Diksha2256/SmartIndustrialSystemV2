package com.smartindustrial.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "production_orders")
public class ProductionOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String orderNumber;

    @Column(nullable = false, length = 100)
    private String productName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

    @Column(nullable = false)
    private int targetQuantity;

    @Column(nullable = false)
    private int producedQuantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status = OrderStatus.PENDING;

    protected ProductionOrder() {
    }

    public ProductionOrder(String orderNumber, String productName, Asset asset, int targetQuantity) {
        this.orderNumber = orderNumber;
        this.productName = productName;
        this.asset = asset;
        this.targetQuantity = targetQuantity;
    }

    public void recordProgress(int quantity) {
        producedQuantity = quantity;
        if (quantity == targetQuantity) {
            status = OrderStatus.COMPLETED;
        } else {
            status = quantity == 0 ? OrderStatus.PENDING : OrderStatus.IN_PROGRESS;
        }
    }

    public Long getId() { return id; }
    public String getOrderNumber() { return orderNumber; }
    public String getProductName() { return productName; }
    public Asset getAsset() { return asset; }
    public int getTargetQuantity() { return targetQuantity; }
    public int getProducedQuantity() { return producedQuantity; }
    public OrderStatus getStatus() { return status; }
}