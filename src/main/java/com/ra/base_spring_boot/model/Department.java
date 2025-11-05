package com.ra.base_spring_boot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "departments")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Department extends BaseObject
{
    @Column(nullable = false, unique = true)
    private String name;
    private String description;
    private String location;
}
