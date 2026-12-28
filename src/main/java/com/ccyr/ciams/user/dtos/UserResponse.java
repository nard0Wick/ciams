package com.ccyr.ciams.user.dtos;

import com.ccyr.ciams.user.Role;

public record UserResponse(
    Long id,
    String name,
    String lastName, 
    String email,
    Role role,
    boolean isActive,
    Long buildingId
) {}
