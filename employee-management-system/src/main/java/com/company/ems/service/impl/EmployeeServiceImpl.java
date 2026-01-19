package com.company.ems.service.impl;

import com.company.ems.dto.request.EmployeeCreateRequestDto;
import com.company.ems.dto.request.EmployeePatchRequestDto;
import com.company.ems.dto.request.EmployeeUpdateRequestDto;
import com.company.ems.dto.response.EmployeeAuditResponseDto;
import com.company.ems.dto.response.EmployeeResponseDto;
import com.company.ems.dto.response.EmployeeStatsResponseDto;
import com.company.ems.entity.Employee;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.EmployeeMapper;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDto createEmployee(EmployeeCreateRequestDto dto) {
        log.info("Creating employee with email={}", dto.getEmail());

        Employee employee = employeeMapper.toEntity(dto);

        employee.setEmail(dto.getEmail().trim().toLowerCase());
        employee.setEmployeeId(generateEmployeeId());
        employee.setIsActive(true);
        employee.setDeleted(false);

        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toResponseDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));
        return employeeMapper.toResponseDto(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDto> getAllEmployees(int page, int size, String sort, String search,
                                                    String department, String designation, Boolean isActive) {
        return advancedSearch(page, size, sort, search, department, designation, isActive);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDto> advancedSearch(int page, int size, String sort, String search,
                                                   String department, String designation, Boolean isActive) {

        Pageable pageable = buildPageable(page, size, sort);

        Page<Employee> result = employeeRepository.searchEmployees(
                normalize(search),
                normalize(department),
                normalize(designation),
                isActive,
                pageable
        );

        return result.map(employeeMapper::toResponseDto);
    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeUpdateRequestDto dto) {
        Employee employee = employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));

        // Email sanitization
        dto.setEmail(dto.getEmail().trim().toLowerCase());

        employeeMapper.updateEntity(dto, employee);
        Employee saved = employeeRepository.save(employee);

        return employeeMapper.toResponseDto(saved);
    }

    @Override
    public EmployeeResponseDto patchEmployee(Long id, EmployeePatchRequestDto dto) {
        Employee employee = employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));

        if (dto.getEmail() != null) {
            dto.setEmail(dto.getEmail().trim().toLowerCase());
        }

        employeeMapper.patchEntity(dto, employee);
        Employee saved = employeeRepository.save(employee);

        return employeeMapper.toResponseDto(saved);
    }

    @Override
    public void softDeleteEmployee(Long id) {
        Employee employee = employeeRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));

        employee.setDeleted(true);
        employeeRepository.save(employee);

        log.warn("Soft deleted employee id={}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeAuditResponseDto getEmployeeAudit(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));
        return employeeMapper.toAuditDto(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeStatsResponseDto getEmployeeStats() {
        long total = employeeRepository.countAllNotDeleted();
        long active = employeeRepository.countActive();
        long inactive = employeeRepository.countInactive();
        BigDecimal totalSalary = employeeRepository.totalSalary();
        BigDecimal avgSalary = employeeRepository.averageSalary();

        return EmployeeStatsResponseDto.builder()
                .totalEmployees(total)
                .activeEmployees(active)
                .inactiveEmployees(inactive)
                .totalSalary(totalSalary)
                .averageSalary(avgSalary)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDto> exportEmployeesAsList(String search, String department, String designation, Boolean isActive) {
        Pageable pageable = Pageable.unpaged();

        Page<Employee> page = employeeRepository.searchEmployees(
                normalize(search),
                normalize(department),
                normalize(designation),
                isActive,
                pageable
        );

        return page.getContent().stream().map(employeeMapper::toResponseDto).toList();
    }

    private Pageable buildPageable(int page, int size, String sort) {
        if (sort == null || sort.isBlank()) {
            return PageRequest.of(page, size, Sort.by("firstName").ascending());
        }

        // sort=firstName,asc
        String[] parts = sort.split(",");
        String field = parts[0];
        Sort.Direction direction = (parts.length > 1 && "desc".equalsIgnoreCase(parts[1]))
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        return PageRequest.of(page, size, Sort.by(direction, field));
    }

    private String normalize(String value) {
        if (value == null) return null;
        String trimmed = value.trim();
        return trimmed.isBlank() ? null : trimmed;
    }

    private String generateEmployeeId() {
        // Example: EMP-8F3A21
        return "EMP-" + UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
    }
}
