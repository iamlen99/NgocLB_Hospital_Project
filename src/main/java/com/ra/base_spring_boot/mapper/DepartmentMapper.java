package com.ra.base_spring_boot.mapper;

import com.ra.base_spring_boot.dto.req.DepartmentRequest;
import com.ra.base_spring_boot.dto.resp.DepartmentDetailResponse;
import com.ra.base_spring_boot.dto.resp.DepartmentResponse;
import com.ra.base_spring_boot.model.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {
    public DepartmentDetailResponse toDetailResponse(Department department) {
        return DepartmentDetailResponse.builder()
                .departmentId(department.getId())
                .departmentName(department.getName())
                .description(department.getDescription())
                .location(department.getLocation())
                .createdBy(department.getCreatedBy() != null ? department.getCreatedBy().getUsername() : null)
                .createdDate(department.getCreatedDate())
                .updatedBy(department.getUpdatedBy() != null ? department.getUpdatedBy().getUsername() : null)
                .updatedDate(department.getUpdatedDate())
                .build();
    }

    public DepartmentResponse toResponse(Department department) {
        return DepartmentResponse.builder()
                .departmentId(department.getId())
                .departmentName(department.getName())
                .build();
    }

    public Department toEntity(DepartmentRequest request) {
        return Department.builder()
                .name(request.getName())
                .location(request.getLocation())
                .description(request.getDescription())
                .build();
    }

    public void updateDepartmentFromRequest(DepartmentRequest request, Department department) {
        department.setName(request.getName());
        department.setDescription(request.getDescription());
        department.setLocation(request.getLocation());
    }
}
