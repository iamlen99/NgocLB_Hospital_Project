package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.DoctorEvaluationRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.req.WeeklyScheduleUpdate;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.dto.resp.ScheduleItem;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.DoctorEvaluation;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.WorkSchedule;
import com.ra.base_spring_boot.repository.*;
import com.ra.base_spring_boot.services.IDoctorManagementService;
import com.ra.base_spring_boot.services.IDoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorManagementServiceImpl implements IDoctorManagementService {
    private final IWorkScheduleRepository workScheduleRepository;
    private final IDoctorEvaluationRepository doctorEvaluationRepository;
    private final IDoctorRepository doctorRepository;
    private final UserRoleRepository userRoleRepository;
    private final IDoctorService doctorService;

    public Page<DoctorResponse> findAllDoctorsWithDepartment(int page, int size, Long departmentId) {
        return doctorRepository.findDoctorsByDepartment_Id(PageRequest.of(page, size), departmentId)
                .map(doctor -> new DoctorResponse(
                                doctor.getId(),
                                doctor.getUser().getUsername(),
                                doctor.getDepartment().getId(),
                                doctor.getDepartment().getName()
                        )
                );
    }

    public DoctorRequest findByDoctorId(Long doctorId, Long departmentId) {
        Doctor doctor = doctorService.findById(doctorId);
        if (!doctor.getDepartment().getId().equals(departmentId)) {
            throw new HttpBadRequest("Doctor Id does not belong to Department");
        }
        UserRole userRole = userRoleRepository.findByUser_Id(doctorId).orElseThrow(() -> new HttpNotFound("Doctor with id " + doctorId + " not found!"));
        DoctorRequest doctorRequest = new DoctorRequest();
        doctorRequest.setId(doctor.getId());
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
            workSchedule.setShift(weeklyScheduleUpdate.getShift());
            workScheduleRepository.save(workSchedule);
        }
        return scheduleItemList;
    }

    public DoctorEvaluation createEvaluation(Long doctorId, DoctorEvaluationRequest doctorEvaluationRequest, Long departmentId) {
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
        return doctorEvaluationRepository.save(doctorEvaluation);
    }

    public void deleteEvaluation(Long evaluationId) {
        if (doctorEvaluationRepository.findById(evaluationId).isPresent()) {
            doctorEvaluationRepository.deleteById(evaluationId);
        }
    }
}
