package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.Action;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AuditLog extends BaseObject {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "action",nullable = false)
    @Enumerated(EnumType.STRING)
    private Action action;

    @ManyToOne
    @JoinColumn(name = "medical_record_id")
    private MedicalRecord medicalRecord;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @Column(name = "ip_address",nullable = false,length = 50)
    private String ipAddress;
}
