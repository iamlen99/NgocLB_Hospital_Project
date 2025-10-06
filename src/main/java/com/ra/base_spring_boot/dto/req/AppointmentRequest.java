package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.base.BaseObject;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AppointmentRequest extends BaseObject {
    @NotNull(message = "Id bác sĩ không được để trống")
    private Long doctorId;

    @NotNull(message = "Id bệnh nhân không được để trống")
    private Long patientId;

    @NotNull(message = "Ngày hẹn không được để trống")
    private LocalDateTime appointmentDate;

    private String note;
}
