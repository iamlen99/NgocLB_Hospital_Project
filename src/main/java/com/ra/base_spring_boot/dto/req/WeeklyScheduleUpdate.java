package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.dto.resp.ScheduleItem;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class WeeklyScheduleUpdate {
    @Future(message = "Start Date must be in the future")
    private LocalDate startDate;
    @Future(message = "End Date must be in the future")
    private LocalDate endDate;
    private String shift;
    @NotNull
    @NotNull(message = "Schedule list cannot be null")
    @NotEmpty(message = "Schedule list cannot be empty")
    private List<@Valid ScheduleItem> scheduleItemList;
}
