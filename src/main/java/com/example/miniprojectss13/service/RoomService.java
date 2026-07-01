package com.example.miniprojectss13.service;

import com.example.miniprojectss13.common.api.PageResponse;
import com.example.miniprojectss13.dto.room.RoomRequest;
import com.example.miniprojectss13.dto.room.RoomResponse;

import java.util.List;

public interface RoomService {
    RoomResponse create(RoomRequest request);

    RoomResponse update(Long id, RoomRequest request);

    RoomResponse getById(Long id);

    PageResponse<RoomResponse> list(int page, int size, String keyword, Long roomTypeId, String status);

    List<RoomResponse> findAvailable(Long roomTypeId);

    void delete(Long id);
}