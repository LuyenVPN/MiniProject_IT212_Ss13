package com.example.miniprojectss13.mapper;

import com.example.miniprojectss13.dto.roomtype.RoomTypeRequest;
import com.example.miniprojectss13.dto.roomtype.RoomTypeResponse;
import com.example.miniprojectss13.entity.RoomType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomTypeMapper {
    RoomTypeResponse toResponse(RoomType roomType);

    @Mapping(target = "id", ignore = true)
    RoomType toEntity(RoomTypeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(RoomTypeRequest request, @org.mapstruct.MappingTarget RoomType roomType);
}