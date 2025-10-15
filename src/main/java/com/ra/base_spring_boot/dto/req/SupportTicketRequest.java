package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.constants.SupportPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SupportTicketRequest {
    @NotBlank(message = "Must enter your subject")
    private String subject;
    @NotBlank(message = "Must enter your description")
    private String description;
    @Pattern(regexp = "LOW|MEDIUM|HIGH|URGENT",message = "Support priority only get: LOW, MEDIUM, HIGH, URGENT")
    private SupportPriority priority;
}
