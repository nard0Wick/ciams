package com.ccyr.ciams.building.mapper;

import com.ccyr.ciams.building.Building;
import com.ccyr.ciams.building.dtos.BuildingResponse;
import com.ccyr.ciams.building.dtos.CreateBuildingRequest;

public class BuildingMapper {
    public static Building createBuildingRequestToBuilding(CreateBuildingRequest createBuildingRequest){
        return new Building(
            createBuildingRequest.name(), 
            createBuildingRequest.isMain(),
            createBuildingRequest.isActive()
        );
    }

    public static BuildingResponse buildingToBuildingResponse(Building building){
        return new BuildingResponse(building.getId(), building.getName(), building.isMain(), building.isActive());
    }
}
