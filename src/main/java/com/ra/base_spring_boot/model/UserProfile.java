package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "user_profile")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserProfile extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "user_id",unique = true)
    private User user;

    @Column(name = "full_name")
    @Length(max = 255)
    @NotBlank
    @NotNull
    private String fullName;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "gender")
    private Boolean gender;

    @Column(name = "address")
    @Length(max = 255)
    private String address;

    @Column(name = "phone")
    @Length(max = 11)
    @Pattern(regexp = "^[0,9]{10,11}$",message = "Phone number = 10 or 11")
    private String phone;

    @Column(name = "avatar_url")
    @Length(max = 255)
    private String avatarUrl;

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
