package com.ccyr.ciams.department.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateDepartmentRequest (
    @NotBlank (message = "Department's name is required.")
    String name,
    @NotBlank (message = "Department's description is required.")
    String description,
    @NotNull (message = "Building's id is required.")
    Long buildingId
){}
