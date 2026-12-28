package com.ccyr.ciams.building.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateBuildingRequest(
    @NotBlank(message = "Building's name is required.") 
    String name,
    @NotNull (message = "Building's significance is required.")
    Boolean isMain
) {}
