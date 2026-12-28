package com.ccyr.ciams.building;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ccyr.ciams.building.dtos.BuildingResponse;
import com.ccyr.ciams.building.dtos.CreateBuildingRequest;
import com.ccyr.ciams.building.dtos.UpdateBuildingRequest;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/buildings")
public class BuildingController {
    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @GetMapping("/{id}")
    public BuildingResponse getBuildingById(@PathVariable Long id) {
        return buildingService.getBuildingById(id);
    }

    @GetMapping
    public Page<BuildingResponse> getBuildings(
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean isMain,
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        return buildingService.searchBuildings(isActive, search, isMain, pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BuildingResponse createBuilding(@Valid @RequestBody CreateBuildingRequest createRequest) {
        return buildingService.createBuilding(createRequest);
    }

    @PutMapping("/{id}")
    public BuildingResponse updateBuilding(@PathVariable Long id,
            @Valid @RequestBody UpdateBuildingRequest updateRequest) {
        return buildingService.updateBuilding(id, updateRequest);
    }

    @PatchMapping("/{id}")
    public BuildingResponse  toggleActiveness(@PathVariable Long id){
        return buildingService.toggleBuildingActiveness(id);
    }   
}
