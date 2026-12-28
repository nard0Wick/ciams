package com.ccyr.ciams.assets.dto;

import com.ccyr.ciams.assets.AssetStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateAssetRequest(
    @NotNull(message = "Asset must be related with a product.")
    Long productId,
    @NotBlank(message = "Asset serial number is required.") 
    String sn,
    @NotNull (message = "Asset status is required.") 
    AssetStatus assetStatus,
    @NotNull(message = "Asset must belong to a department.") 
    Long departmentId
) {}
