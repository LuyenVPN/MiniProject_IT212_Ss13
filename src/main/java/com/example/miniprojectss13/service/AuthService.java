package com.example.miniprojectss13.service;

import com.example.miniprojectss13.dto.auth.AuthResponse;
import com.example.miniprojectss13.dto.auth.LoginRequest;
import com.example.miniprojectss13.dto.auth.RefreshTokenRequest;

public interface AuthService {
    AuthResponse login(LoginRequest request);

    AuthResponse refresh(RefreshTokenRequest request);
}