package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.req.DoctorRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.dto.resp.DoctorResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.repository.AppointmentRepository;
import com.ra.base_spring_boot.repository.IDoctorRepository;
import com.ra.base_spring_boot.repository.PatientRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.services.*;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class PatientAppointmentServiceImpl implements PatientAppointmentService {
    private final IDoctorService doctorService;
    private final PatientService patientService;
    private final AppointmentRepository appointmentRepository;
    private final IUserService userService;
    private final PatientRepository patientRepository;
    private final AppointmentService appointmentService;
    private final UserRoleValidator userRoleValidator;

    public Page<DoctorResponse> getDoctorList(int page, int size) {
        return doctorService.findAll(page, size);
    }

    public DoctorRequest getDoctorByDoctorId(Long id) {
        Doctor doctor = doctorService.findById(id);
        return DoctorRequest.builder()
                .id(doctor.getId())
                .doctorName(doctor.getUser().getUsername())
                .departmentName(doctor.getDepartment().getName())
                .licenseNumber(String.valueOf(doctor.getLicenseNumber()))
                .specialization(String.valueOf(doctor.getSpecialization()))
                .build();
    }

    public Appointment createAppointment(AppointmentRequest appointmentRequest) {
        Doctor doctor = doctorService.findById(appointmentRequest.getDoctorId());
        Patient patient = patientService.findById(appointmentRequest.getPatientId());
        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentDate(appointmentRequest.getAppointmentDate())
                .note(appointmentRequest.getNote())
                .status(AppointmentStatus.PENDING)
                .build();
        return appointmentRepository.save(appointment);
    }

    public Page<AppointmentResponse> getMineAppointmentList(int page, int size) {
        User userLogin = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(userLogin)) {
            throw new HttpBadRequest("You are not allowed to perform this operation");
        }
        Patient patient = patientRepository.findPatientByUser_id(userLogin.getId());
        return appointmentRepository.findAppointmentsByPatient_Id(PageRequest.of(page, size), patient.getId())
                .map(
                        appointment -> new AppointmentResponse(
                                appointment.getId(),
                                appointment.getDoctor().getUser().getUsername(),
                                appointment.getPatient().getFullName(),
                                appointment.getAppointmentDate(),
                                appointment.getNote()
                        )
                );
    }

    public Appointment cancelAppointment(Long id) {
        Appointment appointment = appointmentService.findById(id);
        User userLogin = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(userLogin)) {
            throw new HttpBadRequest("You are not allowed to perform this operation");
        }
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new HttpBadRequest("The Appointment has already been cancelled");
        }
        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new HttpBadRequest("Can not cancel a competed appointment");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return appointmentRepository.save(appointment);
    }

    public Appointment rescheduleAppointment(Long id, LocalDateTime newAppointmentDate) {
        Appointment appointment = appointmentService.findById(id);
        User userLogin = userService.getAuthenticatedUser().getUser();
        if (!userRoleValidator.isPatient(userLogin)) {
            throw new HttpBadRequest("You are not allowed to perform this operation");
        }
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new HttpBadRequest("Cannot reschedule a cancelled appointment");
        }
        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new HttpBadRequest("Cannot reschedule a completed appointment");
        }
        if (appointment.getAppointmentDate().isBefore(LocalDateTime.now())) {
            throw new HttpBadRequest("New appointment date must be in the future");
        }
        appointment.setAppointmentDate(newAppointmentDate);
        appointment.setStatus(AppointmentStatus.RESCHEDULED);
        return appointmentRepository.save(appointment);
    }

}
