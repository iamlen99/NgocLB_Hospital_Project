package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.DepartmentRequest;
import com.ra.base_spring_boot.dto.resp.DepartmentDetailResponse;
import com.ra.base_spring_boot.dto.resp.DepartmentResponse;
import com.ra.base_spring_boot.model.Department;
import org.springframework.data.domain.Page;

public interface DepartmentService {
    Department findById(Long id);

    DepartmentDetailResponse findDepartmentById(Long id);

    Page<DepartmentResponse> getAllDepartments(int page, int size);

    DepartmentDetailResponse addDepartment(DepartmentRequest userRequest);

    void updateDepartment(Long id, DepartmentRequest userRequest);

    void deleteDepartment(Long id);
}
