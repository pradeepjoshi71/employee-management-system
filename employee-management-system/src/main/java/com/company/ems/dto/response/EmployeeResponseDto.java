package com.company.ems.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDto {

    private Long id;
    private String employeeId;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    private String department;
    private String designation;

    private BigDecimal salary;
    private LocalDate hireDate;
    private Boolean isActive;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
