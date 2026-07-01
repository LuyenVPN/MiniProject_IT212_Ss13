package com.example.miniprojectss13.dto.roomtype;

import com.example.miniprojectss13.domain.enums.RecordStatus;

import java.math.BigDecimal;

public record RoomTypeResponse(
        Long id,
        String typeName,
        String description,
        BigDecimal basePrice,
        Integer maxAdults,
        Integer maxChildren,
        Integer capacity,
        RecordStatus status
) {
}