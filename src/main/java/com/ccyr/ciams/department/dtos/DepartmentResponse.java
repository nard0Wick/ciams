package com.ccyr.ciams.department.dtos;

public record DepartmentResponse (
    Long id,
    String name,
    String description,
    Long buildingId,
    boolean isActive
){}
