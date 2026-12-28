package com.ccyr.ciams.user.dtos;

import com.ccyr.ciams.user.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUserRequest (
    @NotBlank(message = "Name is required")
    String name,
    @NotBlank(message = "Last name is required")
    String lastName,
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    String email,
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long.")
    String password,
    @NotNull(message = "Role field is required")
    Role role,
    boolean isActive,
    Long buildingId
) {}
