package com.ccyr.ciams.product.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RelocateProductRequest(
    @NotNull(message = "Product's id is required.") 
    Long id,
    @Positive(message = "Product's quantity must be greater than zero. ")
    int quantity
){}
