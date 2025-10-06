package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Department;
import com.ra.base_spring_boot.repository.IDepartmentRepository;
import com.ra.base_spring_boot.services.IDepartmentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IDepartmentServiceImpl implements IDepartmentService {
    @Autowired
    private IDepartmentRepository iDepartmentRepository;

    public Department findById(Long id){
        return iDepartmentRepository.findById(id).orElseThrow(()->new HttpNotFound("Department not found"));
    }
}
