package com.ra.base_spring_boot.dto.req;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabResultDTO {
    @NotNull(message = "Lab request Id cannot be null")
    private Long labRequestId;

    private String resultValue;

    private MultipartFile resultFile;

    private String note;
}
