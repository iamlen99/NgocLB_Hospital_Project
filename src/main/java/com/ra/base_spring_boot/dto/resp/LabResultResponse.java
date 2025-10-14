package com.ra.base_spring_boot.dto.resp;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LabResultResponse {
    private Long id;

    private Long lapRequestId;

    private String resultValue;

    private String resultFile;

    private String note;
}
