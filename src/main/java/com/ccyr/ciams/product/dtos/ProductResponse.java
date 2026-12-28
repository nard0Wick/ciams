package com.ccyr.ciams.product.dtos;

import java.time.Instant;


public record ProductResponse (
    Long id,
    String name,
    String description,
    String model,
    int availableQuantity,
    boolean isActive,
    Instant createdAt,
    Instant updatedAt
){}
