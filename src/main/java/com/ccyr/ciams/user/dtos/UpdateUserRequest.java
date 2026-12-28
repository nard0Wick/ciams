package com.ccyr.ciams.user.dtos;

import com.ccyr.ciams.user.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRequest(
    @NotBlank(message = "Name is required.")
    String name,
    @NotBlank(message = "Last name is required.")
    String lastName,
    @NotNull (message = "Role field is required.")
    Role role,
    Long buildingId
){}
