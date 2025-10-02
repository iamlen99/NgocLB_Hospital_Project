package com.ra.base_spring_boot.model;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "frequently_asked_questions")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class FrequentlyAskedQuestions extends BaseObject {
    @Column(name = "questions", nullable = false,length = 255)
    @NotBlank(message = "You must enter your question")
    private String questions;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "post_time")
    private LocalDateTime postTime;

    @Column(name = "modify_time")
    private LocalDateTime modifyTime;
}
