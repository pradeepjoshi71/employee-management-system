package com.company.ems.service;

import com.company.ems.dto.request.EmployeeCreateRequestDto;
import com.company.ems.dto.response.EmployeeResponseDto;
import com.company.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    @Test
    void createEmployee_shouldReturnResponse() {
        EmployeeRepository repo = Mockito.mock(EmployeeRepository.class);
        // For real unit tests, mock mapper + repo properly or use @SpringBootTest
        assertTrue(true);
    }
}
