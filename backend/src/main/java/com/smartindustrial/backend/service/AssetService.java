package com.smartindustrial.backend.service;

import com.smartindustrial.backend.dto.AssetRequest;
import com.smartindustrial.backend.dto.AssetResponse;
import com.smartindustrial.backend.entity.Asset;
import com.smartindustrial.backend.exception.DuplicateResourceException;
import com.smartindustrial.backend.exception.ResourceNotFoundException;
import com.smartindustrial.backend.repository.AssetRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AssetService {

    private final AssetRepository repository;

    public AssetService(AssetRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<AssetResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public AssetResponse findById(Long id) {
        return toResponse(getAsset(id));
    }

    public AssetResponse create(AssetRequest request) {
        if (repository.existsByAssetCode(request.assetCode())) {
            throw new DuplicateResourceException("Asset code already exists");
        }
        Asset asset = new Asset();
        copy(request, asset);
        return toResponse(repository.save(asset));
    }

    public AssetResponse update(Long id, AssetRequest request) {
        Asset asset = getAsset(id);
        if (repository.existsByAssetCodeAndIdNot(request.assetCode(), id)) {
            throw new DuplicateResourceException("Asset code already exists");
        }
        copy(request, asset);
        return toResponse(asset);
    }

    public void delete(Long id) {
        repository.delete(getAsset(id));
    }

    private Asset getAsset(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found: " + id));
    }

    private void copy(AssetRequest request, Asset asset) {
        asset.setAssetCode(request.assetCode());
        asset.setMachineName(request.machineName());
        asset.setCategory(request.category());
        asset.setLocation(request.location());
        asset.setPurchaseDate(request.purchaseDate());
        asset.setStatus(request.status());
    }

    private AssetResponse toResponse(Asset asset) {
        return new AssetResponse(asset.getId(), asset.getAssetCode(), asset.getMachineName(),
                asset.getCategory(), asset.getLocation(), asset.getPurchaseDate(), asset.getStatus());
    }
}