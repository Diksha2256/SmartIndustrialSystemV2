package com.smartindustrial.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "maintenance_records")
public class MaintenanceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false)
    private LocalDate scheduledDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MaintenanceStatus status;

    @Column(length = 1000)
    private String repairNotes;

    private LocalDate completedDate;
    private LocalDate nextMaintenanceDate;

    protected MaintenanceRecord() {
    }

    public MaintenanceRecord(Asset asset, String title, LocalDate scheduledDate) {
        this.asset = asset;
        this.title = title;
        this.scheduledDate = scheduledDate;
        this.status = MaintenanceStatus.SCHEDULED;
    }

    public void update(MaintenanceStatus status, String repairNotes, LocalDate nextDate) {
        this.status = status;
        this.repairNotes = repairNotes;
        this.nextMaintenanceDate = nextDate;
        this.completedDate = status == MaintenanceStatus.COMPLETED ? LocalDate.now() : null;
    }

    public Long getId() { return id; }
    public Asset getAsset() { return asset; }
    public String getTitle() { return title; }
    public LocalDate getScheduledDate() { return scheduledDate; }
    public MaintenanceStatus getStatus() { return status; }
    public String getRepairNotes() { return repairNotes; }
    public LocalDate getCompletedDate() { return completedDate; }
    public LocalDate getNextMaintenanceDate() { return nextMaintenanceDate; }
}