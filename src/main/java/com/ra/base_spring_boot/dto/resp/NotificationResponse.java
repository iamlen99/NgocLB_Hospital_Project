package com.ra.base_spring_boot.dto.resp;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class NotificationResponse
{
    private Long id;

    private String title;

    private String message;

    private String type;

    private boolean read;

    private LocalDateTime createdAt;
}
