package com.example.miniprojectss13.service.impl;

import com.example.miniprojectss13.common.api.PageResponse;
import com.example.miniprojectss13.domain.enums.RecordStatus;
import com.example.miniprojectss13.dto.roomtype.RoomTypeRequest;
import com.example.miniprojectss13.dto.roomtype.RoomTypeResponse;
import com.example.miniprojectss13.entity.RoomType;
import com.example.miniprojectss13.exception.ResourceNotFoundException;
import com.example.miniprojectss13.mapper.RoomTypeMapper;
import com.example.miniprojectss13.repository.RoomTypeRepository;
import com.example.miniprojectss13.service.RoomTypeService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@Transactional
public class RoomTypeServiceImpl implements RoomTypeService {

    private final RoomTypeRepository roomTypeRepository;
    private final RoomTypeMapper roomTypeMapper;

    public RoomTypeServiceImpl(RoomTypeRepository roomTypeRepository, RoomTypeMapper roomTypeMapper) {
        this.roomTypeRepository = roomTypeRepository;
        this.roomTypeMapper = roomTypeMapper;
    }

    @Override
    public RoomTypeResponse create(RoomTypeRequest request) {
        RoomType roomType = roomTypeMapper.toEntity(request);
        if (roomType.getStatus() == null) {
            roomType.setStatus(RecordStatus.ACTIVE);
        }
        return roomTypeMapper.toResponse(roomTypeRepository.save(roomType));
    }

    @Override
    public RoomTypeResponse update(Long id, RoomTypeRequest request) {
        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found: " + id));
        roomTypeMapper.updateEntity(request, roomType);
        if (roomType.getStatus() == null) {
            roomType.setStatus(RecordStatus.ACTIVE);
        }
        return roomTypeMapper.toResponse(roomTypeRepository.save(roomType));
    }

    @Override
    @Transactional(readOnly = true)
    public RoomTypeResponse getById(Long id) {
        return roomTypeMapper.toResponse(roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found: " + id)));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RoomTypeResponse> list(int page, int size, String keyword) {
        var pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        var result = StringUtils.hasText(keyword)
                ? roomTypeRepository.findByTypeNameContainingIgnoreCase(keyword, pageable).map(roomTypeMapper::toResponse)
                : roomTypeRepository.findAll(pageable).map(roomTypeMapper::toResponse);
        return new PageResponse<>(result.getContent(), result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    @Override
    public void delete(Long id) {
        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found: " + id));
        roomTypeRepository.delete(roomType);
    }
}