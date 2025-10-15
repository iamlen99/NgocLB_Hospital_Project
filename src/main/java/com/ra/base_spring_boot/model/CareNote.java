package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "care_notes")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CareNote extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "patient_user_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "nurse_user_id")
    private Doctor nurse;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "care_note_id", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VitalSign> vitalSigns;

    private String note;
}
