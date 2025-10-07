package com.ra.base_spring_boot.services.impl.reportImpl;

import com.ra.base_spring_boot.dto.resp.PatientReport;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.services.report.PatientReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientReportServiceImpl implements PatientReportService {
    private final PatientRepository patientRepository;

    @Override
    public PatientReport getPatientReport() {
        List<Patient> patients = patientRepository.findAll();
        return PatientReport.builder()
                .totalPatients(getTotalPatients())
                .patientsThisMonth(getPatientsThisMonth(patients))
                .byGender(getPatientsByGender(patients))
                .byAge(getPatientsByAge(patients))
                .build();
    }

    @Override
    public Long getTotalPatients() {
        return patientRepository.count();
    }

    @Override
    public Long getPatientsThisMonth(List<Patient> patients) {
        return patientRepository.countPatientsThisMonth();
    }

    @Override
    public Map<String, Long> getPatientsByGender(List<Patient> patients) {
        return patients.stream()
                .collect(Collectors.groupingBy(this::getGenderGroup, Collectors.counting()));
    }

    @Override
    public Map<String, Long> getPatientsByAge(List<Patient> patients) {
        return patients.stream()
                .collect(Collectors.groupingBy(this::getAgeGroup, Collectors.counting()));
    }

    private String getGenderGroup(Patient patient) {
        if (patient.getGender() == null) return "Unknown";
        return patient.getGender() ? "Male" : "Female";
    }

    private String getAgeGroup(Patient patient) {
        if (patient.getDateOfBirth() == null) return "Unknown";
        LocalDate today = LocalDate.now();
        int age = Period.between(patient.getDateOfBirth(), today).getYears();
        if (age <= 18) {
            return "0-18";
        } else if (age <= 40) {
            return "19-40";
        } else if (age <= 60) {
            return "41-60";
        }
        return "60+";
    }
}
