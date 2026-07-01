package com.example.miniprojectss13.config;

import com.example.miniprojectss13.domain.enums.AccountStatus;
import com.example.miniprojectss13.domain.enums.UserRole;
import com.example.miniprojectss13.entity.User;
import com.example.miniprojectss13.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User admin = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("Admin@123"))
                        .fullName("System Administrator")
                        .email("admin@hotel.local")
                        .phone("0000000000")
                        .role(UserRole.ADMIN)
                        .status(AccountStatus.ACTIVE)
                        .build();
                userRepository.save(admin);
            }
        };
    }
}