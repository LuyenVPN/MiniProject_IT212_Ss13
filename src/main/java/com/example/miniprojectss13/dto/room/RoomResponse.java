package com.example.miniprojectss13.dto.room;

import com.example.miniprojectss13.domain.enums.RoomStatus;

public record RoomResponse(
        Long id,
        Long roomTypeId,
        String roomTypeName,
        String roomCode,
        String roomName,
        String floor,
        String block,
        RoomStatus status,
        Boolean smokingAllowed,
        String description
) {
}