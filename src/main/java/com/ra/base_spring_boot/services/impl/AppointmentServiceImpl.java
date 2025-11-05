package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.AppointmentRequest;
import com.ra.base_spring_boot.dto.resp.AppointmentDetailResponse;
import com.ra.base_spring_boot.dto.resp.AppointmentResponse;
import com.ra.base_spring_boot.exception.HttpBadRequest;
import com.ra.base_spring_boot.exception.HttpForbidden;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.mapper.AppointmentMapper;
import com.ra.base_spring_boot.model.*;
import com.ra.base_spring_boot.model.constants.AppointmentStatus;
import com.ra.base_spring_boot.model.constants.MedicalRecordStatus;
import com.ra.base_spring_boot.repository.AppointmentRepository;
import com.ra.base_spring_boot.repository.DoctorRepository;
import com.ra.base_spring_boot.repository.MedicalRecordRepository;
import com.ra.base_spring_boot.services.AppointmentService;
import com.ra.base_spring_boot.services.DoctorService;
import com.ra.base_spring_boot.services.UserService;
import com.ra.base_spring_boot.services.PatientService;
import com.ra.base_spring_boot.validation.UserRoleValidator;
import jakarta.persistence.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final UserService userService;
    private final AppointmentRepository appointmentRepository;
    private final DoctorService doctorService;
    private final PatientService patientService;
    private final UserRoleValidator userRoleValidator;
    private final AppointmentMapper appointmentMapper;
    private final DoctorRepository doctorRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    @Override
    public Appointment findById(Long id)
    {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("Appointment not found"));
    }

    @Override
    public AppointmentDetailResponse findAppointmentById(Long id) {
        Appointment appointment = findById(id);
        return appointmentMapper.toDetailResponse(appointment);
    }

    @Override
    public Page<AppointmentResponse> getAllAppointmentsByDepartmentId(Long departmentId, int page, int size)
    {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
//        return appointmentRepository.findAllAppointments(departmentId, pageable);
        return appointmentRepository.findAll(pageable).map(appointmentMapper::toResponse);
    }

    @Override
    public Page<AppointmentResponse> getAllAppointmentsByCurrentDoctor(int page, int size)
    {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            Doctor doctor = doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new HttpNotFound("Doctor not found"));
            return appointmentRepository.findAllAppointmentsByCurrentDoctor(doctor.getId(), pageable);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    @Override
    public AppointmentDetailResponse getAppointmentByIdAndCurrentDoctor(Long appointmentId)
    {
        User user = userService.getAuthenticatedUser().getUser();
        if (userRoleValidator.isDoctor(user)) {
            doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new HttpNotFound("Doctor not found"));
            return findAppointmentById(appointmentId);
        }
        throw new HttpForbidden("You are not allowed to perform this operation");
    }

    @Override
    public AppointmentDetailResponse addAppointment(Long departmentId, AppointmentRequest request)
    {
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
        appointmentRepository.save(appointment);

        return appointmentMapper.toDetailResponse(appointment);
    }

    @Override
    public void updateAppointment(Long id, Long departmentId, AppointmentRequest request)
    {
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
    public void deleteAppointment(Long id)
    {
        Appointment existingAppointment = findById(id);
        appointmentRepository.delete(existingAppointment);
    }

    @Override
    public void assignAppointment(Long appointmentId)
    {
        Appointment existingAppointment = findById(appointmentId);
        existingAppointment.setStatus(AppointmentStatus.CONFIRMED);

        MedicalRecord medicalRecord = MedicalRecord.builder()
                .patient(existingAppointment.getPatient())
                .doctor(existingAppointment.getDoctor())
                .department(existingAppointment.getDoctor().getDepartment())
                .text(existingAppointment.getNote())
                .build();
        medicalRecordRepository.save(medicalRecord);
        appointmentRepository.save(existingAppointment);
    }

    @Override
    public void cancelAppointment(Long appointmentId)
    {
        Appointment existingAppointment = findById(appointmentId);
        existingAppointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(existingAppointment);
    }

    @Override
    public void changeAppointmentStatus(Long appointmentId, String status)
    {
        AppointmentStatus appointmentStatusEnum;
        try {
            appointmentStatusEnum = AppointmentStatus.valueOf(status);
        } catch (IllegalArgumentException e) {
            throw new HttpBadRequest("Invalid status value");
        }
        Appointment existingAppointment = findById(appointmentId);
        existingAppointment.setStatus(appointmentStatusEnum);
        appointmentRepository.save(existingAppointment);
    }
}
