package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.DoctorEvaluationRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.req.WeeklyScheduleUpdate;
import com.ra.base_spring_boot.dto.resp.DoctorEvaluationResponse;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.dto.resp.ScheduleItem;
import com.ra.base_spring_boot.model.DoctorEvaluation;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DoctorManagementService {
    Page<DoctorResponse> findAllDoctorsWithDepartment(int page, int size, Long departmentId);
    DoctorRequest findByDoctorId(Long doctorId,Long departmentId);
    List<ScheduleItem> updateWeeklySchedule(Long doctorId, WeeklyScheduleUpdate weeklyScheduleUpdate, Long departmentId);
    DoctorEvaluationResponse createEvaluation(Long doctorId, DoctorEvaluationRequest doctorEvaluationRequest, Long departmentId);
    void deleteEvaluation(Long evaluationId);
}
