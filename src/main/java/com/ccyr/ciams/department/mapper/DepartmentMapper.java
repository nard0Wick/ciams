package com.ccyr.ciams.department.mapper;

import com.ccyr.ciams.building.Building;
import com.ccyr.ciams.department.Department;
import com.ccyr.ciams.department.dtos.CreateDepartmentRequest;
import com.ccyr.ciams.department.dtos.DepartmentResponse;

public class DepartmentMapper {
    public static Department createDepartmentRequestToDepartment(CreateDepartmentRequest createRequest, Building building){
        return new Department(
            createRequest.name(),
            createRequest.description(),
            building
        );
    }

    public static DepartmentResponse departmentToDepartmentResponse(Department department) {
        return new DepartmentResponse(
            department.getId(), 
            department.getName(), 
            department.getDescription(),
            department.getBuilding().getId(),
            department.isActive()
        );
    }
}
