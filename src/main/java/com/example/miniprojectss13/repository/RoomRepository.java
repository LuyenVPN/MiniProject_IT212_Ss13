package com.example.miniprojectss13.repository;

import com.example.miniprojectss13.domain.enums.RoomStatus;
import com.example.miniprojectss13.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Optional<Room> findByRoomCode(String roomCode);

    List<Room> findByStatus(RoomStatus status);

    List<Room> findByRoomType_IdAndStatus(Long roomTypeId, RoomStatus status);

    Page<Room> findByRoomCodeContainingIgnoreCaseOrRoomNameContainingIgnoreCase(
            String roomCode,
            String roomName,
            Pageable pageable);

    Page<Room> findByRoomType_IdAndStatus(Long roomTypeId, RoomStatus status, Pageable pageable);

    Page<Room> findByStatus(RoomStatus status, Pageable pageable);
}