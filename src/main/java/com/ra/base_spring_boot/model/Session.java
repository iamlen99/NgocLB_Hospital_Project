package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "session")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Session extends BaseObject {
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "login_time",nullable = false)
    private LocalDateTime loginTime;

    @Column(name = "logout_time",nullable = false)
    private LocalDateTime logoutTime;

    @Column(name = "token",nullable = false,length = 255)
    private String token;
}
