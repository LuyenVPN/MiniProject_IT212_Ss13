package com.example.miniprojectss13.repository;

import com.example.miniprojectss13.domain.enums.RecordStatus;
import com.example.miniprojectss13.entity.RoomType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoomTypeRepository extends JpaRepository<RoomType, Long> {
    Optional<RoomType> findByTypeName(String typeName);

    List<RoomType> findByStatus(RecordStatus status);

    Page<RoomType> findByTypeNameContainingIgnoreCase(String typeName, Pageable pageable);
}