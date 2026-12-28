package com.ccyr.ciams.building.dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateBuildingRequest(
    @NotBlank (message = "Building's name is required.")
    String name,
    boolean isMain,
    boolean isActive
) {}
