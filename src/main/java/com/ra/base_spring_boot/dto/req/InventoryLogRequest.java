package com.ra.base_spring_boot.dto.req;

import com.ra.base_spring_boot.model.constants.TransitionType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class InventoryLogRequest
{
    @NotNull(message = "Drug ID cannot be null")
    private Long drugId;

    @NotNull(message = "Transition type cannot be null")
    private TransitionType transitionType;

    @Min(value = 0, message = "Quantity must be greater than or equal to 0")
    private int quantity;

    @FutureOrPresent(message = "Transition date must be present or future")
    private LocalDateTime transitionDate;
}
