package com.ccyr.ciams.department;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ccyr.ciams.department.dtos.CreateDepartmentRequest;
import com.ccyr.ciams.department.dtos.DepartmentResponse;
import com.ccyr.ciams.department.dtos.UpdateDepartmentRequest;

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
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/{id}")
    public DepartmentResponse getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @GetMapping
    public Page<DepartmentResponse> searchDepartments(
        @RequestParam(required = false) Long buildingId,
        @RequestParam(required = false) String name,
        @RequestParam(name = "page", defaultValue = "0") Integer page,
        @RequestParam(name = "size", defaultValue = "10") Integer size){
        Pageable pageable = PageRequest.of(page, size);
        return departmentService.searchDepartments(buildingId, name, pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponse createDepartment(@Valid @RequestBody CreateDepartmentRequest createDepartmentRequest){
        return departmentService.createDepartment(createDepartmentRequest);
    }

    @PutMapping("/{id}")
    public DepartmentResponse updateDepartment(@PathVariable Long id, @Valid @RequestBody UpdateDepartmentRequest updateRequest) {
        return departmentService.updateDepartment(id, updateRequest);
    }

    @PatchMapping("/{id}")
    public DepartmentResponse toggleActiveness(@PathVariable Long id){
        return departmentService.toggleDepartmentActiveness(id);
    }
    
    
    
}
