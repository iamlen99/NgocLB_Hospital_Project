package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DoctorEvaluationRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.req.WeeklyScheduleUpdate;
import com.ra.base_spring_boot.dto.resp.DoctorEvaluationResponse;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.dto.resp.ScheduleItem;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.DoctorEvaluation;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.WorkSchedule;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.DoctorManagementService;
import com.ra.base_spring_boot.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorManagementServiceImpl implements DoctorManagementService {
    private final WorkScheduleRepository workScheduleRepository;
    private final DoctorEvaluationRepository doctorEvaluationRepository;
    private final DoctorRepository doctorRepository;
    private final UserRoleRepository userRoleRepository;
    private final DoctorService doctorService;

    public Page<DoctorResponse> findAllDoctorsWithDepartment(int page, int size, Long departmentId) {
        return doctorRepository.findDoctorsByDepartment_Id(PageRequest.of(page, size), departmentId)
                .map(doctor -> {
                            String roleName = null;
                            if (doctor.getUser().getUserRoles() != null && !doctor.getUser().getUserRoles().isEmpty()) {
                                UserRole userRole = doctor.getUser().getUserRoles().iterator().next();
                                if (userRole != null && userRole.getRole() != null && userRole.getRole().getRoleName() != null) {
                                    roleName = userRole.getRole().getRoleName().name();
                                }
                            }
                            return new DoctorResponse(
                                    doctor.getId(),
                                    doctor.getUser().getUsername(),
                                    doctor.getDepartment().getId(),
                                    doctor.getDepartment().getName(),
                                    roleName
                            );
                        }
                );
    }

    public DoctorRequest findByDoctorId(Long doctorId, Long departmentId) {
        Doctor doctor = doctorService.findById(doctorId);
        if (!doctor.getDepartment().getId().equals(departmentId)) {
            throw new HttpBadRequest("Doctor Id does not belong to Department");
        }
        Long userId = doctor.getUser().getId();

        UserRole userRole = userRoleRepository.findByUser_Id(userId)
                .orElseThrow(() -> new HttpNotFound("UserRole for doctor with id " + doctorId + " not found!"));
        DoctorRequest doctorRequest = new DoctorRequest();
        doctorRequest.setId(doctor.getId());
        doctorRequest.setDoctorName(doctor.getUser().getUsername());
        doctorRequest.setDepartmentId(doctor.getDepartment().getId());
        doctorRequest.setDepartmentName(doctor.getDepartment().getName());
        doctorRequest.setSpecialization(doctor.getSpecialization());
        doctorRequest.setLicenseNumber(doctor.getLicenseNumber());
        doctorRequest.setRoleName(userRole.getRole().getRoleName());
        return doctorRequest;
    }

    public List<ScheduleItem> updateWeeklySchedule(Long doctorId, WeeklyScheduleUpdate weeklyScheduleUpdate, Long departmentId) {
        Doctor doctor = doctorService.findById(doctorId);
        if (!doctor.getDepartment().getId().equals(departmentId)) {
            throw new HttpBadRequest("Doctor Id does not belong to Department");
        }
        workScheduleRepository.deleteByDoctorAndDateBetween(doctor, weeklyScheduleUpdate.getStartDate(), weeklyScheduleUpdate.getEndDate());
        List<ScheduleItem> scheduleItemList = new ArrayList<>();
        for (ScheduleItem scheduleItem : weeklyScheduleUpdate.getScheduleItemList()) {
            WorkSchedule workSchedule = new WorkSchedule();
            workSchedule.setDoctor(doctor);
            workSchedule.setDate(scheduleItem.getDate());
            workSchedule.setShift(scheduleItem.getShift());
            workScheduleRepository.save(workSchedule);
            scheduleItemList.add(scheduleItem);
        }
        return scheduleItemList;
    }

    public DoctorEvaluationResponse createEvaluation(Long doctorId, DoctorEvaluationRequest doctorEvaluationRequest, Long departmentId) {
        Doctor doctor = doctorService.findById(doctorId);
        if (!doctor.getDepartment().getId().equals(departmentId)) {
            throw new HttpBadRequest("Doctor Id does not belong to Department");
        }
        DoctorEvaluation doctorEvaluation = DoctorEvaluation.builder()
                .doctor(doctor)
                .attitude(doctorEvaluationRequest.getAttitude())
                .comment(doctorEvaluationRequest.getComment())
                .punctuality(doctorEvaluationRequest.getPunctuality())
                .workQuality(doctorEvaluationRequest.getWorkQuality())
                .build();
         doctorEvaluationRepository.save(doctorEvaluation);
        DoctorEvaluationResponse doctorEvaluationResponse = DoctorEvaluationResponse.builder()
                .doctorId(doctor.getId())
                .doctorName(doctor.getUser().getUsername())
                .attitude(doctorEvaluationRequest.getAttitude())
                .comment(doctorEvaluationRequest.getComment())
                .punctuality(doctorEvaluationRequest.getPunctuality())
                .workQuality(doctorEvaluationRequest.getWorkQuality())
                .build();
        return doctorEvaluationResponse;
    }

    public void deleteEvaluation(Long evaluationId) {
        if (doctorEvaluationRepository.findById(evaluationId).isPresent()) {
            doctorEvaluationRepository.deleteById(evaluationId);
        }
    }
}
