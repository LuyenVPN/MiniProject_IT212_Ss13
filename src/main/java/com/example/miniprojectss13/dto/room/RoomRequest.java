package com.example.miniprojectss13.dto.room;

import com.example.miniprojectss13.domain.enums.RoomStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RoomRequest(
        @NotNull(message = "Room type is required") Long roomTypeId,
        @NotBlank(message = "Room code is required") String roomCode,
        String roomName,
        String floor,
        String block,
        @NotNull(message = "Room status is required") RoomStatus status,
        @NotNull(message = "Smoking flag is required") Boolean smokingAllowed,
        String description
) {
}