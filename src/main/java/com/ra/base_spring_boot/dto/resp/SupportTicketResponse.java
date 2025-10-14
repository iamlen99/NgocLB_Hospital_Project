package com.ra.base_spring_boot.dto.resp;

import com.ra.base_spring_boot.model.constants.SupportPriority;
import com.ra.base_spring_boot.model.constants.SupportStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SupportTicketResponse {
    private Long id;
    private String subject;
    private String description;
    private SupportPriority priority;
    private SupportStatus status;
    private String createdAt;
}
