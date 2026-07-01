package com.example.miniprojectss13.service;

import com.example.miniprojectss13.common.api.PageResponse;
import com.example.miniprojectss13.dto.roomtype.RoomTypeRequest;
import com.example.miniprojectss13.dto.roomtype.RoomTypeResponse;

public interface RoomTypeService {
    RoomTypeResponse create(RoomTypeRequest request);

    RoomTypeResponse update(Long id, RoomTypeRequest request);

    RoomTypeResponse getById(Long id);

    PageResponse<RoomTypeResponse> list(int page, int size, String keyword);

    void delete(Long id);
}