package com.example.miniprojectss13.dto.auth;

import com.example.miniprojectss13.dto.user.UserResponse;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresIn,
        UserResponse user
) {
}