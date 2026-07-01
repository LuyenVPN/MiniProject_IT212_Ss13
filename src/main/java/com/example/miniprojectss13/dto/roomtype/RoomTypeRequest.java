package com.example.miniprojectss13.dto.roomtype;

import com.example.miniprojectss13.domain.enums.RecordStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RoomTypeRequest(
        @NotBlank(message = "Type name is required") String typeName,
        String description,
        @NotNull(message = "Base price is required") BigDecimal basePrice,
        @NotNull(message = "Max adults is required") Integer maxAdults,
        @NotNull(message = "Max children is required") Integer maxChildren,
        @NotNull(message = "Capacity is required") Integer capacity,
        RecordStatus status
) {
}