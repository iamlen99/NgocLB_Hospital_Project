package com.ra.base_spring_boot.services.impl.reportImpl;

import com.ra.base_spring_boot.dto.resp.DoctorReport;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.repository.IDoctorRepository;
import com.ra.base_spring_boot.services.report.DoctorReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorReportServiceImpl implements DoctorReportService {
    private final IDoctorRepository doctorRepository;

    @Override
    public DoctorReport getDoctorReport() {
        List<Doctor> doctors = doctorRepository.findAll();
        return DoctorReport.builder()
                .totalDoctors(getTotalDoctors())
                .byDepartment(getDoctorsByDepartment(doctors))
                .bySpecialization(getDoctorsBySpecialization(doctors))
                .build();
    }

    @Override
    public Long getTotalDoctors() {
        return doctorRepository.count();
    }

    @Override
    public Map<String, Long> getDoctorsByDepartment(List<Doctor> doctors) {
        return doctors.stream()
                .collect(Collectors.groupingBy(doctor -> doctor.getDepartment().getName(), Collectors.counting()));
    }

    @Override
    public Map<String, Long> getDoctorsBySpecialization(List<Doctor> doctors) {
        return doctors.stream()
                .collect(Collectors.groupingBy(Doctor::getSpecialization, Collectors.counting()));
    }
}

