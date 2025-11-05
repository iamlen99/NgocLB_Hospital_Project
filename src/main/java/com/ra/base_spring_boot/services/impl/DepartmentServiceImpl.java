package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DepartmentRequest;
import com.ra.base_spring_boot.dto.resp.DepartmentDetailResponse;
import com.ra.base_spring_boot.dto.resp.DepartmentResponse;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.mapper.DepartmentMapper;
import com.ra.base_spring_boot.model.Department;
import com.ra.base_spring_boot.repository.DepartmentRepository;
import com.ra.base_spring_boot.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public Department findById(Long id)
    {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Department not found"));
    }

    @Override
    public DepartmentDetailResponse findDepartmentById(Long id)
    {
        Department department = findById(id);
        return departmentMapper.toDetailResponse(department);
    }

    @Override
    public Page<DepartmentResponse> getAllDepartments(int page, int size)
    {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return departmentRepository.findAll(pageable)
                .map(departmentMapper::toResponse);
    }

    @Override
    public DepartmentDetailResponse addDepartment(DepartmentRequest departmentRequest)
    {
        if (departmentRepository.existsByName(departmentRequest.getName())) {
            throw new HttpConflict("Department name already exists");
        }

        Department department = departmentMapper.toEntity(departmentRequest);
        departmentRepository.save(department);

        return departmentMapper.toDetailResponse(department);
    }

    @Override
    public void updateDepartment(Long id, DepartmentRequest departmentRequest)
    {
        Department existingDepartment = findById(id);
        if (!existingDepartment.getName().equals(departmentRequest.getName())
                && departmentRepository.existsByName(departmentRequest.getName())) {
            throw new HttpConflict("Department name already exists");
        }
        departmentMapper.updateDepartmentFromRequest(departmentRequest, existingDepartment);
        departmentRepository.save(existingDepartment);
    }

    @Override
    public void deleteDepartment(Long id)
    {
        Department existingDepartment = findById(id);
        departmentRepository.delete(existingDepartment);
    }
}
