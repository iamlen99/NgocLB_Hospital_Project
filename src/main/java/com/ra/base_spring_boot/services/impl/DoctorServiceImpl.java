package com.ra.base_spring_boot.services.impl;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.model.constants.RoleName;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class DoctorServiceImpl implements IDoctorService {
    private final IDoctorRepository doctorRepository;
    private final IDepartmentService departmentService;
    private final IUserService userService;
    private final IRoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserRoleService userRoleService;


    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new HttpNotFound("Doctor with id " + id + " not found!"));
    }

    public Page<DoctorResponse> findAll(int page, int size) {
        return doctorRepository.findAll(PageRequest.of(page, size))
                .map(
                        doctor -> new DoctorResponse(
                                doctor.getId(),
                                doctor.getUser().getUsername(),
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName()
                        )
                );
    }

    public Doctor create(DoctorRequest doctorRequest) {
        User user = userService.findById(doctorRequest.getUserId());
        Doctor doctor = Doctor.builder()
                .user(user)
                .department(departmentService.findById(doctorRequest.getDepartmentId()))
                .licenseNumber(String.valueOf(doctorRequest.getLicenseNumber()))
                .specialization(String.valueOf(doctorRequest.getSpecialization()))
                .build();
        Doctor newDoctor = doctorRepository.save(doctor);
        if (!doctorRequest.getRoleName().equals((RoleName.ROLE_DOCTOR)) && !doctorRequest.getRoleName().equals((RoleName.ROLE_NURSE))) {
            throw new HttpBadRequest("Available ROLE_DOCTOR or ROLE_NURSE");
        }
        Role role = roleRepository.findByRoleName(doctorRequest.getRoleName()).orElseThrow(() -> new HttpNotFound("Role with name " + doctorRequest.getRoleName() + " not found!"));
        UserRole userRole = new UserRole();
        userRole.setRole(role);
        userRole.setUser(newDoctor.getUser());
        userRoleRepository.save(userRole);
        return newDoctor;
    }

    public Doctor update(DoctorRequest doctorRequest, Long id) {
        Doctor doctorUpdate = findById(id);
        doctorUpdate.setDepartment(departmentService.findById(doctorRequest.getDepartmentId()));
        doctorUpdate.setUser(userService.findById(doctorRequest.getId()));
        doctorUpdate.setSpecialization(doctorRequest.getSpecialization());
        doctorUpdate.setLicenseNumber(doctorRequest.getLicenseNumber());

        Doctor doctorSaved = doctorRepository.save(doctorUpdate);
        if (doctorRequest.getRoleName() != null) {
            Role role = roleRepository.findByRoleName(doctorRequest.getRoleName()).orElseThrow(() -> new HttpNotFound("Role with name " + doctorRequest.getRoleName() + " not found!"));
            if (!role.getRoleName().equals((RoleName.ROLE_DOCTOR)) && !role.getRoleName().equals((RoleName.ROLE_NURSE))) {
                throw new HttpBadRequest("Available ROLE_DOCTOR or ROLE_NURSE");
            }
            UserRole userRole = userRoleService.findByUserAndRole(doctorUpdate.getId(), role.getId());
            userRole.setRole(role);
            userRole.setUser(doctorSaved.getUser());
            userRoleRepository.save(userRole);
        }
        return doctorSaved;
    }

    public void delete(Long id) {
        if (doctorRepository.findById(id).isPresent()) {
            doctorRepository.deleteById(id);
        }
    }
}

