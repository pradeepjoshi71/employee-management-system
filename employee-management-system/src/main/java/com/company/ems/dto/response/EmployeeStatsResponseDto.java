package com.company.ems.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeStatsResponseDto {
    private long totalEmployees;
    private long activeEmployees;
    private long inactiveEmployees;
    private BigDecimal totalSalary;
    private BigDecimal averageSalary;
}
