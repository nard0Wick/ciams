package com.ccyr.ciams.product.dtos;

import java.util.List;

import com.ccyr.ciams.assets.dto.CreateAssetRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record CreateProductRequest(
    @NotBlank(message = "Product name is required.") 
    String name,
    @NotBlank(message = "Product description is required.") 
    String description,
    @NotBlank(message = "Product model is required.")
    String model,
    boolean isActive,
    List<@Valid CreateAssetRequest> assets

    // @NotBlank(message = "Serial number is required.")
    // String sn,
    // @PositiveOrZero(message = "Product available quantity should be greater than or equal to zero.")
    // int availableQuantity,
    // @NotNull(message = "Product cannot be orphan.")
    // Long departmentId
) {}

