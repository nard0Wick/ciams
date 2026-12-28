package com.ccyr.ciams.building;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ccyr.ciams.building.dtos.BuildingResponse;
import com.ccyr.ciams.building.dtos.CreateBuildingRequest;
import com.ccyr.ciams.building.dtos.UpdateBuildingRequest;
import com.ccyr.ciams.building.mapper.BuildingMapper;
import com.ccyr.ciams.utils.exceptions.DuplicateResourceException;
import com.ccyr.ciams.utils.exceptions.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class BuildingService {
    private final BuildingRepository buildingRepository;

    public BuildingService(BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

    public BuildingResponse getMainBuilding() {
        Building building = buildingRepository.findByIsMainTrue()
                .orElseThrow(() -> new ResourceNotFoundException("No main building was found."));
        return BuildingMapper.buildingToBuildingResponse(building);
    }

    public Page<BuildingResponse> searchBuildings(Boolean isActive, String search, Boolean isMain, Pageable pageable) {
        // if (Boolean.TRUE.equals(isMain)) {
        //     Building building = buildingRepository.findByMainTrue().orElse(null);
        //     if (building != null) {
        //         return new PageImpl<>(List.of(BuildingMapper.buildingToBuildingResponse(building)),
        //                 PageRequest.of(0, 1), 1);
        //     }
        // }
        return buildingRepository.searchBuildings(isActive, search, isMain, pageable)
                .map(b -> BuildingMapper.buildingToBuildingResponse(b));
    }

    public BuildingResponse getBuildingById(Long id) {
        Building building = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building with id: " + id + " not found."));
        return BuildingMapper.buildingToBuildingResponse(building);
    }

    @Transactional
    public BuildingResponse createBuilding(CreateBuildingRequest request) {
        if (buildingRepository.existsByName(request.name().trim())) {
            throw new DuplicateResourceException("Building: " + request.name() + " has already been created.");
        }
        Building building = BuildingMapper.createBuildingRequestToBuilding(request);
        Building response = buildingRepository.save(building);

        if (request.isMain()){
            buildingRepository.setIsMainById(response.getId());
        }

        return BuildingMapper.buildingToBuildingResponse(response);
    }

    @Transactional
    public BuildingResponse updateBuilding(Long id, UpdateBuildingRequest updateRequest) {
        Building building = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building with id: " + id + " not found."));
        building.setName(updateRequest.name());
        if(building.isMain() != updateRequest.isMain()){
            building.setIsMain(updateRequest.isMain());
            if(updateRequest.isMain()){
                buildingRepository.setIsMainById(building.getId());
            }
        }
        return BuildingMapper.buildingToBuildingResponse(building);
    }

    @Transactional
    public BuildingResponse toggleBuildingActiveness(Long id) {
        Building building = buildingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Building with id: " + id + " not found."));
        building.setActive(!building.isActive());
        return BuildingMapper.buildingToBuildingResponse(building);
    }

}
