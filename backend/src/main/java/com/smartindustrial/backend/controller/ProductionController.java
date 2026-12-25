package com.smartindustrial.backend.controller;

import com.smartindustrial.backend.dto.*;
import com.smartindustrial.backend.service.ProductionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/production")
public class ProductionController {

    private final ProductionService service;

    public ProductionController(ProductionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductionOrderResponse> findAll() {
        return service.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductionOrderResponse create(@Valid @RequestBody ProductionOrderRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}/progress")
    public ProductionOrderResponse updateProgress(@PathVariable("id") Long id,
            @Valid @RequestBody ProgressRequest request) {
        return service.updateProgress(id, request);
    }
}