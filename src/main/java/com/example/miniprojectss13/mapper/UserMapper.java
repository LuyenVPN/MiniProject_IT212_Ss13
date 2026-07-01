package com.example.miniprojectss13.mapper;

import com.example.miniprojectss13.dto.user.UserResponse;
import com.example.miniprojectss13.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
}