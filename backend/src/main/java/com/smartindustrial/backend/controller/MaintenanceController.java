package com.smartindustrial.backend.controller;

import com.smartindustrial.backend.dto.*;
import com.smartindustrial.backend.service.MaintenanceService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService service;

    public MaintenanceController(MaintenanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<MaintenanceResponse> findAll(
            @RequestParam(name = "assetId", required = false) Long assetId) {
        return service.findAll(assetId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponse schedule(@Valid @RequestBody MaintenanceRequest request) {
        return service.schedule(request);
    }

    @PutMapping("/{id}")
    public MaintenanceResponse update(@PathVariable("id") Long id,
                                      @Valid @RequestBody MaintenanceUpdateRequest request) {
        return service.update(id, request);
    }
}