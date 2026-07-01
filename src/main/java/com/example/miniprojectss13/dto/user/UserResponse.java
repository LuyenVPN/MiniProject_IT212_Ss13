package com.example.miniprojectss13.dto.user;

import com.example.miniprojectss13.domain.enums.AccountStatus;
import com.example.miniprojectss13.domain.enums.UserRole;

public record UserResponse(
        Long id,
        String username,
        String fullName,
        String email,
        String phone,
        UserRole role,
        AccountStatus status
) {
}