package com.ra.base_spring_boot.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "lab_result")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id")
    private LabRequest labRequest;

    @Column(name = "result_value", length = 100)
    private String resultValue;

    @Column(name = "result_file")
    private String resultFile;

    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by")
    private Doctor doctor;

    @Column(name = "verified_date")
    private LocalDateTime verifiedDate;

    @PrePersist
    public void prePersist() {
        this.verifiedDate = LocalDateTime.now();
    }
}
