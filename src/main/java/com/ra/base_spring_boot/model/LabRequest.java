package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.Status;
import jakarta.persistence.*;
import lombok.*;
import org.aspectj.weaver.ast.Test;

import java.time.LocalDateTime;

@Entity
@Table(name = "lab_request")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LabRequest extends BaseObject {

    @ManyToOne
    @JoinColumn(name = "visit_encounter_id")
    private VisitEncounter visitEncounter;

    @ManyToOne
    @JoinColumn(name = "lab_test_id")
    private LabTest labTest;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @Column(name = "status",columnDefinition = "PENDING")
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "requested_date")
    private LocalDateTime requestedDate;

    @ManyToOne
    @JoinColumn(name = "created_by_id")
    private User createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by_id")
    private User updatedBy;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;
}
