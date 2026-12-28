package com.ccyr.ciams.product.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateProductRequest (
    @NotBlank(message = "Product's name is required.")
    String name,
    @NotBlank(message = "Product's description is required.")
    String description,
    @NotBlank(message = "Product's model is required.")
    String model
    // @NotNull(message = "Product cannot be orphan.")
    // Long departmentId
){}
