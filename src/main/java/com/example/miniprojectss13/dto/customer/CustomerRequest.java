package com.example.miniprojectss13.dto.customer;

import com.example.miniprojectss13.domain.enums.AccountStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record CustomerRequest(
        @NotBlank(message = "Full name is required") String fullName,
        String gender,
        LocalDate dateOfBirth,
        String phone,
        @Email(message = "Email must be valid") String email,
        String idType,
        String idNumber,
        String address,
        String note,
        AccountStatus status
) {
}