package com.ccyr.ciams.building.dtos;

public record BuildingResponse (
    Long id,
    String name,
    boolean isMain,
    boolean isActive
){}
