package com.example.miniprojectss13.dto.customer;

import com.example.miniprojectss13.domain.enums.AccountStatus;

import java.time.LocalDate;

public record CustomerResponse(
        Long id,
        String fullName,
        String gender,
        LocalDate dateOfBirth,
        String phone,
        String email,
        String idType,
        String idNumber,
        String address,
        String note,
        AccountStatus status
) {
}