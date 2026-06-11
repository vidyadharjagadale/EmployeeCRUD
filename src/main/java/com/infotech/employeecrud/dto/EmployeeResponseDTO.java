package com.infotech.employeecrud.dto;

import java.math.BigDecimal;

public record EmployeeResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        String department,
        BigDecimal salary
) {}