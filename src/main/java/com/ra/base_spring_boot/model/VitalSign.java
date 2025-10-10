package com.ra.base_spring_boot.model;


import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "vitalSign")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class VitalSign extends BaseObject {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nurse_id")
    private Doctor nurse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "care_note_id")
    private CareNote careNote;

    @Column(name = "blood_pressure", length = 10)
    private String bloodPressure; // BP

    @Column(name = "heart_rate")
    private Integer heartRate; // HR

    @Column(name = "temperature")
    private Double temperature; //Temp

    @Column(name = "spo2")
    private Integer spo2; // SpO2

    private String note;
}
