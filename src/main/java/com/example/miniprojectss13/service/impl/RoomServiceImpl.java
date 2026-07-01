package com.example.miniprojectss13.service.impl;

import com.example.miniprojectss13.common.api.PageResponse;
import com.example.miniprojectss13.domain.enums.RoomStatus;
import com.example.miniprojectss13.dto.room.RoomRequest;
import com.example.miniprojectss13.dto.room.RoomResponse;
import com.example.miniprojectss13.entity.Room;
import com.example.miniprojectss13.entity.RoomType;
import com.example.miniprojectss13.exception.ConflictException;
import com.example.miniprojectss13.exception.ResourceNotFoundException;
import com.example.miniprojectss13.mapper.RoomMapper;
import com.example.miniprojectss13.repository.RoomRepository;
import com.example.miniprojectss13.repository.RoomTypeRepository;
import com.example.miniprojectss13.service.RoomService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final RoomMapper roomMapper;

    public RoomServiceImpl(RoomRepository roomRepository, RoomTypeRepository roomTypeRepository, RoomMapper roomMapper) {
        this.roomRepository = roomRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.roomMapper = roomMapper;
    }

    @Override
    public RoomResponse create(RoomRequest request) {
        if (roomRepository.findByRoomCode(request.roomCode()).isPresent()) {
            throw new ConflictException("Room code already exists: " + request.roomCode());
        }
        RoomType roomType = roomTypeRepository.findById(request.roomTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found: " + request.roomTypeId()));
        Room room = roomMapper.toEntity(request);
        room.setRoomType(roomType);
        return roomMapper.toResponse(roomRepository.save(room));
    }

    @Override
    public RoomResponse update(Long id, RoomRequest request) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + id));
        Room existing = roomRepository.findByRoomCode(request.roomCode()).orElse(null);
        if (existing != null && !existing.getId().equals(id)) {
            throw new ConflictException("Room code already exists: " + request.roomCode());
        }
        RoomType roomType = roomTypeRepository.findById(request.roomTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found: " + request.roomTypeId()));
        roomMapper.updateEntity(request, room);
        room.setRoomType(roomType);
        return roomMapper.toResponse(roomRepository.save(room));
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getById(Long id) {
        return roomMapper.toResponse(roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + id)));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RoomResponse> list(int page, int size, String keyword, Long roomTypeId, String status) {
        var pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        var result = StringUtils.hasText(keyword)
                ? roomRepository.findByRoomCodeContainingIgnoreCaseOrRoomNameContainingIgnoreCase(keyword, keyword, pageable).map(roomMapper::toResponse)
                : roomTypeId != null && StringUtils.hasText(status)
                ? roomRepository.findByRoomType_IdAndStatus(roomTypeId, parseRoomStatus(status), pageable).map(roomMapper::toResponse)
                : StringUtils.hasText(status)
                ? roomRepository.findByStatus(parseRoomStatus(status), pageable).map(roomMapper::toResponse)
                : roomRepository.findAll(pageable).map(roomMapper::toResponse);
        return new PageResponse<>(result.getContent(), result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> findAvailable(Long roomTypeId) {
        List<Room> rooms = roomTypeId == null
                ? roomRepository.findByStatus(RoomStatus.AVAILABLE)
                : roomRepository.findByRoomType_IdAndStatus(roomTypeId, RoomStatus.AVAILABLE);
        return rooms.stream().map(roomMapper::toResponse).toList();
    }

    @Override
    public void delete(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + id));
        roomRepository.delete(room);
    }

    private RoomStatus parseRoomStatus(String status) {
        try {
            return RoomStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new com.example.miniprojectss13.exception.InvalidRequestException("Invalid room status: " + status);
        }
    }
}