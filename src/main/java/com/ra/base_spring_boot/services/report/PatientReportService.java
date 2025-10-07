package com.ra.base_spring_boot.services.report;

import com.ra.base_spring_boot.dto.resp.PatientReport;
import com.ra.base_spring_boot.model.Patient;

import java.util.List;
import java.util.Map;

public interface PatientReportService {
    PatientReport getPatientReport();
    Long getTotalPatients();
    Long getPatientsThisMonth(List<Patient> patients);
    Map<String, Long> getPatientsByGender(List<Patient> patients);
    Map<String, Long> getPatientsByAge(List<Patient> patients);
}



