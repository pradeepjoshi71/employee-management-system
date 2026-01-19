package com.company.ems.service;

import com.company.ems.dto.request.EmployeeCreateRequestDto;
import com.company.ems.dto.request.EmployeePatchRequestDto;
import com.company.ems.dto.request.EmployeeUpdateRequestDto;
import com.company.ems.dto.response.EmployeeAuditResponseDto;
import com.company.ems.dto.response.EmployeeResponseDto;
import com.company.ems.dto.response.EmployeeStatsResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDto createEmployee(EmployeeCreateRequestDto dto);

    EmployeeResponseDto getEmployeeById(Long id);

    Page<EmployeeResponseDto> getAllEmployees(
            int page,
            int size,
            String sort,
            String search,
            String department,
            String designation,
            Boolean isActive
    );

    Page<EmployeeResponseDto> advancedSearch(
            int page,
            int size,
            String sort,
            String search,
            String department,
            String designation,
            Boolean isActive
    );

    EmployeeResponseDto updateEmployee(Long id, EmployeeUpdateRequestDto dto);

    EmployeeResponseDto patchEmployee(Long id, EmployeePatchRequestDto dto);

    void softDeleteEmployee(Long id);

    EmployeeAuditResponseDto getEmployeeAudit(Long id);

    EmployeeStatsResponseDto getEmployeeStats();

    List<EmployeeResponseDto> exportEmployeesAsList(String search, String department, String designation, Boolean isActive);
}
