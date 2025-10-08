package com.ra.base_spring_boot.services.report;

import com.ra.base_spring_boot.dto.resp.DoctorReport;
import com.ra.base_spring_boot.model.Doctor;
import java.util.List;
import java.util.Map;

public interface DoctorReportService {
    DoctorReport getDoctorReport();

    Long getTotalDoctors();

    Map<String, Long> getDoctorsByDepartment(List<Doctor> doctors);

    Map<String, Long> getDoctorsBySpecialization(List<Doctor> doctors);
}

