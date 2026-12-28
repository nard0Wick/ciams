package com.ccyr.ciams.department;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ccyr.ciams.building.Building;
import com.ccyr.ciams.building.BuildingRepository;
import com.ccyr.ciams.department.dtos.CreateDepartmentRequest;
import com.ccyr.ciams.department.dtos.DepartmentResponse;
import com.ccyr.ciams.department.dtos.UpdateDepartmentRequest;
import com.ccyr.ciams.department.mapper.DepartmentMapper;
import com.ccyr.ciams.utils.exceptions.DuplicateResourceException;
import com.ccyr.ciams.utils.exceptions.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final BuildingRepository buildingRepository;

    public DepartmentService(DepartmentRepository departmentRepository, BuildingRepository buildingRepository) {
        this.departmentRepository = departmentRepository;
        this.buildingRepository = buildingRepository;
    }

    public Page<DepartmentResponse> getAllDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable).map(d -> DepartmentMapper.departmentToDepartmentResponse(d));
    }

    public DepartmentResponse getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department with id: " + id + " not found."));

        return DepartmentMapper.departmentToDepartmentResponse(department);
    }

    @Transactional
    public DepartmentResponse createDepartment(CreateDepartmentRequest createRequest) {
        Building building = buildingRepository.findById(createRequest.buildingId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Building with id: " + createRequest.buildingId() + " not found."));
        if (departmentRepository.existsByBuildingIdAndName(createRequest.buildingId(), createRequest.name().trim())) {
            throw new DuplicateResourceException("Department with name: " + createRequest.name()
                    + "already related to the building with id: " + createRequest.buildingId());
        }
        Department department = DepartmentMapper.createDepartmentRequestToDepartment(createRequest, building);
        Department savedDepartment = departmentRepository.save(department);
        return DepartmentMapper.departmentToDepartmentResponse(savedDepartment);
    }

    @Transactional 
    public DepartmentResponse updateDepartment(Long departmentId, UpdateDepartmentRequest updateRequest){
        Department department = departmentRepository.findById(departmentId)
            .orElseThrow(() -> new ResourceNotFoundException("Department with id: " + departmentId + " not found."));
        
        Building building = buildingRepository.findById(updateRequest.buildingId())
            .orElseThrow(() -> new ResourceNotFoundException("Building with id: " + updateRequest.buildingId() + " not found"));
        
        if(!department.getName().trim().equalsIgnoreCase(updateRequest.name().toLowerCase().trim()) 
            || !department.getBuilding().getId().equals(updateRequest.buildingId())){
            
            if(departmentRepository.existsByBuildingIdAndName(updateRequest.buildingId(), updateRequest.name().trim())){
                throw new DuplicateResourceException("Department with name: " + updateRequest.name() + " already exists in building id: " + updateRequest.buildingId() + ".");
            }
            department.setName(updateRequest.name());
            department.setBuilding(building);
        }
        
        department.setDescription(updateRequest.description());

        return DepartmentMapper.departmentToDepartmentResponse(department);
    }

    @Transactional
    public DepartmentResponse toggleDepartmentActiveness(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Department with id: " + departmentId + " not found."));

        department.setActive(!department.isActive());

        return DepartmentMapper.departmentToDepartmentResponse(department);
    }

    public Page<DepartmentResponse> searchDepartments(Long buildingId, String name, Pageable pageable) {
        return departmentRepository.findByBuildingIdAndName(buildingId, name, pageable)
                .map(d -> DepartmentMapper.departmentToDepartmentResponse(d));
    }
}
