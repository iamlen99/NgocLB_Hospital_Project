package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "patients")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Patient extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(length = 50, nullable = false, unique = true)
    @NotBlank(message = "Can't blank patient code")
    private String patientCode;

    @Column(length = 255, nullable = false)
    @NotBlank(message = "Can't blank patient name")
    private String fullName;

    @Column(name = "date_of_birth")
    private LocalDate DateOfBirth;

    @Column(name = "gender")
    private Boolean gender;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "phone", length = 11)
    @Pattern(regexp = "[0,9]{10,11}", message = "Phone number must be less or equal than 11 digits")
    private String phone;

    @Column(name = "insurance_number",length = 12, unique = true)
    private String insuranceNumber;

    @Column(name = "emergency_contact",length = 11)
    @Pattern(regexp = "[0,9]{10,11}",message = "Phone number must be less or equal than 11 digits" )
    private String emergencyContact;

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
