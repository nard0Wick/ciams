package com.ccyr.ciams.assets.dto;

import com.ccyr.ciams.assets.AssetStatus;

public record AssetResponse(
        Long id,
        String sn,
        AssetStatus assetStatus,
        LocationDetails locationDetails) {
    public record LocationDetails(
        Long buildingId,
        String buildingName,
        Long departmentId,
        String departmentName
    ) {}
}
