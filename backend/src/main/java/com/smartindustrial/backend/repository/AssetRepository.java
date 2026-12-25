package com.smartindustrial.backend.repository;

import com.smartindustrial.backend.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartindustrial.backend.entity.AssetStatus;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    boolean existsByAssetCode(String assetCode);
        long countByStatus(AssetStatus status);

    boolean existsByAssetCodeAndIdNot(String assetCode, Long id);
}