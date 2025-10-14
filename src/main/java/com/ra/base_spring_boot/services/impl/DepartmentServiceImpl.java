package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DepartmentRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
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

    @Override
    public Department findById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Department not found"));
    }

    @Override
    public Page<Department> getAllDepartments(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return departmentRepository.findAll(pageable);
    }

    @Override
    public Department addDepartment(DepartmentRequest departmentRequest) {
        if (departmentRepository.existsByName(departmentRequest.getName())) {
            throw new HttpConflict("Department name already exists");
        }

        Department department = Department.builder()
                .name(departmentRequest.getName())
                .location(departmentRequest.getLocation())
                .description(departmentRequest.getDescription())
                .build();
        return departmentRepository.save(department);
    }

    @Override
    public void updateDepartment(Long id, DepartmentRequest departmentRequest) {
        Department existingDepartment = findById(id);
        if (!existingDepartment.getName().equals(departmentRequest.getName())
                && departmentRepository.existsByName(departmentRequest.getName())) {
            throw new HttpConflict("Department name already exists");
        }
        existingDepartment.setName(departmentRequest.getName());
        existingDepartment.setDescription(departmentRequest.getDescription());
        existingDepartment.setLocation(departmentRequest.getLocation());
        departmentRepository.save(existingDepartment);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department existingDepartment = findById(id);
        departmentRepository.delete(existingDepartment);
    }
}
