package com.example.miniprojectss13.mapper;

import com.example.miniprojectss13.dto.room.RoomRequest;
import com.example.miniprojectss13.dto.room.RoomResponse;
import com.example.miniprojectss13.entity.Room;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    @Mapping(source = "roomType.id", target = "roomTypeId")
    @Mapping(source = "roomType.typeName", target = "roomTypeName")
    RoomResponse toResponse(Room room);

    @Mapping(target = "roomType", ignore = true)
    @Mapping(target = "id", ignore = true)
    Room toEntity(RoomRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roomType", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(RoomRequest request, @org.mapstruct.MappingTarget Room room);
}