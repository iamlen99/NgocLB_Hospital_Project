package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "lab_result")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LabResult extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "lab_request_id")
    private LabRequest labRequest;

    @Column(name = "result_value",length = 100)
    private String resultValue;

    @Column(name = "result_file",length = 255)
    private String resultFile;

    @Column(name = "note")
    private String note;

    @ManyToOne
    @JoinColumn(name = "verified_by_id")
    private Doctor verifiedBy;

    @Column(name = "verified_date")
    private LocalDateTime verifiedDate;
}
