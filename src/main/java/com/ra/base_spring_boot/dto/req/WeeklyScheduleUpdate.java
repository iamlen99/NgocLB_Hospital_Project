package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.dto.resp.ScheduleItem;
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
   private LocalDate startDate;
   private LocalDate endDate;
   private String shift;
   private List<ScheduleItem> scheduleItemList;
}
