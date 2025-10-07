package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.resp.PatientResponse;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;

    public Patient findById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
    }

    public Page<PatientResponse> findAllByDepartmentId(Long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return patientRepository.findAllPatientsByDepartmentId(departmentId, pageable);
    }

    public Patient findByIdAndDepartmentId(Long id, Long departmentId) {
        return patientRepository.findPatientByIdAndDepartmentId(id, departmentId)
                .orElseThrow(() -> new HttpNotFound("Patient with id " + id + " not found!"));
    }

//    public Patient create(PatientRequest patientRequest, Long roleId) {
//        Patient patient = new Patient();
//        patient.setUser(userService.findById(patientRequest.getId()));
//        patient.setDepartment(departmentService.findById(patientRequest.getDepartmentId()));
//        patient.setCreatedBy(userService.getAuthenticatedUser().getUser());
//        patient.setCreatedDate(LocalDateTime.now());
//        Patient newPatient = patientRepository.save(patient);
//        if (roleId != null) {
//            Role role = roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role with id " + roleId + " not found!"));
//            if (role != null) {
//                UserRole userRole = new UserRole();
//                userRole.setRole(role);
//                userRole.setUser(newPatient.getUser());
//                userRoleRepository.save(userRole);
//            }
//        }
//        return newPatient;
//    }
//
//    public Patient update(PatientRequest patientRequest, Long id, Long roleId) {
//        Patient patientUpdate = findById(id);
//        patientUpdate.setDepartment(departmentService.findById(patientRequest.getDepartmentId()));
//        patientUpdate.setUser(userService.findById(patientRequest.getId()));
//        patientUpdate.setSpecialization(patientRequest.getSpecialization());
//        patientUpdate.setLicenseNumber(patientRequest.getLicenseNumber());
//        patientUpdate.setUpdatedBy(userService.getAuthenticatedUser().getUser());
//        patientUpdate.setUpdatedDate(LocalDateTime.now());
//        Patient patientSaved = patientRepository.save(patientUpdate);
//        if (roleId != null) {
//            UserRole userRole = userRoleService.findByUserAndRole(id, roleId);
//            if (userRole != null) {
//                userRole.setUser(patientUpdate.getUser());
//                userRole.setRole(roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role with id " + roleId + " not found!")));
//                userRoleRepository.save(userRole);
//            } else {
//                UserRole newUserRole = new UserRole();
//                newUserRole.setUser(patientUpdate.getUser());
//                newUserRole.setRole(roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role with id " + roleId + " not found!")));
//                userRoleRepository.save(newUserRole);
//            }
//        }
//        return patientSaved;
//    }
//
//    public void delete(Long id) {
//        if (patientRepository.findById(id).isPresent()) {
//            patientRepository.deleteById(id);
//        }
//    }

}
