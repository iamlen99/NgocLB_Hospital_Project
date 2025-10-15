package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class FeedbackRequest {
    @NotNull(message = "Must enter the receiver ID")
    private Long receiverId;
    private Long appointmentId;
    @NotBlank(message = "Enter your messenger or comment")
    private String content;
    private Integer rating;
    private Boolean anonymous;
}
