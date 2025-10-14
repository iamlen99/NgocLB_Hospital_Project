package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.Appointment;
import com.ra.base_spring_boot.model.Doctor;
import com.ra.base_spring_boot.model.Patient;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.repository.AppointmentRepository;
import com.ra.base_spring_boot.services.AppointmentService;
import com.ra.base_spring_boot.services.IDoctorService;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.PatientService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final IUserService userService;
    private final AppointmentRepository appointmentRepository;
    private final IDoctorService doctorService;
    private final PatientService patientService;
    private final UserRoleValidator userRoleValidator;

    @Override
    public Appointment findById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Appointment not found"));
    }

    @Override
    public Page<AppointmentResponse> getAllAppointmentsByDepartmentId(Long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return appointmentRepository.findAllAppointments(departmentId, pageable);
    }

    @Override
    public Page<AppointmentResponse> getAllAppointmentsByCurrentDoctor(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            return appointmentRepository.findAllAppointmentsByCurrentDoctor(user.getId(), pageable);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    @Override
    public AppointmentResponse getAppointmentByIdAndCurrentDoctor(Long appointmentId) {
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            return appointmentRepository.findAppointmentByIdAndCurrentDoctor(appointmentId, user.getId());
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    @Override
    public Appointment addAppointment(Long departmentId, AppointmentRequest request) {
        Doctor doctor = doctorService.findById(request.getDoctorId());

        if (!doctor.getDepartment().getId().equals(departmentId)) {
            throw new HttpBadRequest("Doctor does not belong to this department");
        }

        Patient patient = patientService.findById(request.getPatientId());

        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentDate(request.getAppointmentDate())
                .note(request.getNote())
                .build();
        return appointmentRepository.save(appointment);
    }

    @Override
    public void updateAppointment(Long id, Long departmentId, AppointmentRequest request) {
        Appointment existingAppointment = findById(id);

        if (!existingAppointment.getDoctor().getId().equals(request.getDoctorId())) {
            Doctor doctor = doctorService.findById(request.getDoctorId());
            if (!doctor.getDepartment().getId().equals(departmentId)) {
                throw new HttpBadRequest("Doctor does not belong to this department");
            }
            existingAppointment.setDoctor(doctor);
        }

        if (!existingAppointment.getPatient().getId().equals(request.getPatientId())) {
            Patient patient = patientService.findById(request.getPatientId());
            existingAppointment.setPatient(patient);
        }

        existingAppointment.setAppointmentDate(request.getAppointmentDate());
        existingAppointment.setNote(request.getNote());

        appointmentRepository.save(existingAppointment);
    }

    @Override
    public void deleteAppointment(Long id) {
        Appointment existingAppointment = findById(id);
        appointmentRepository.delete(existingAppointment);
    }

    @Override
    public void assignAppointment(Long appointmentId) {
        Appointment existingAppointment = findById(appointmentId);
        existingAppointment.setStatus(AppointmentStatus.CONFIRMED);
        appointmentRepository.save(existingAppointment);
    }

    @Override
    public void cancelAppointment(Long appointmentId) {
        Appointment existingAppointment = findById(appointmentId);
        existingAppointment.setStatus(AppointmentStatus.CONFIRMED);
        appointmentRepository.save(existingAppointment);
    }

    @Override
    public void changeAppointmentStatus(Long appointmentId, AppointmentStatus status) {
        Appointment existingAppointment = findById(appointmentId);
        existingAppointment.setStatus(status);
        appointmentRepository.save(existingAppointment);
    }
}
