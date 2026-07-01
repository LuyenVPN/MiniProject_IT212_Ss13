package com.example.miniprojectss13.service.impl;

import com.example.miniprojectss13.dto.auth.AuthResponse;
import com.example.miniprojectss13.dto.auth.LoginRequest;
import com.example.miniprojectss13.dto.auth.RefreshTokenRequest;
import com.example.miniprojectss13.entity.User;
import com.example.miniprojectss13.domain.enums.AccountStatus;
import com.example.miniprojectss13.exception.InvalidRequestException;
import com.example.miniprojectss13.mapper.UserMapper;
import com.example.miniprojectss13.repository.UserRepository;
import com.example.miniprojectss13.security.JwtProperties;
import com.example.miniprojectss13.security.JwtService;
import com.example.miniprojectss13.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final JwtProperties jwtProperties;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           UserRepository userRepository,
                           JwtService jwtService,
                           UserMapper userMapper,
                           JwtProperties jwtProperties) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.userMapper = userMapper;
        this.jwtProperties = jwtProperties;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new InvalidRequestException("Invalid credentials"));

        return buildResponse(user);
    }

    @Override
    public AuthResponse refresh(RefreshTokenRequest request) {
        if (!jwtService.isRefreshToken(request.refreshToken())) {
            throw new InvalidRequestException("Invalid refresh token");
        }

        String username = jwtService.extractUsername(request.refreshToken());
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new InvalidRequestException("User not found"));

        if (user.getStatus() != AccountStatus.ACTIVE) {
            throw new InvalidRequestException("User account is inactive");
        }

        return buildResponse(user);
    }

    private AuthResponse buildResponse(User user) {
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        return new AuthResponse(accessToken, refreshToken, "Bearer", jwtProperties.expiration(), userMapper.toResponse(user));
    }
}