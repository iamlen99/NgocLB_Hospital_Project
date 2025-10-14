package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import com.ra.base_spring_boot.model.constants.LabRequestStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "lab_request")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabRequest extends BaseObject {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id")
    private VisitEncounter visitEncounter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id")
    private LabTest labTest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @Enumerated(EnumType.STRING)
    private LabRequestStatus status;

    @Column(name = "requested_date")
    private LocalDateTime requestedDate;

    @PrePersist
    public void prePersist() {
        this.status = LabRequestStatus.PENDING;
        this.requestedDate = LocalDateTime.now();
    }
}
