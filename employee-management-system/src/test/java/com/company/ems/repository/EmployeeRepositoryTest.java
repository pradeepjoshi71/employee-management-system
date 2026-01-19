package com.company.ems.repository;

import com.company.ems.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void shouldSaveEmployee() {
        Employee e = Employee.builder()
                .employeeId("EMP-TEST01")
                .firstName("Amit")
                .lastName("Sharma")
                .email("amit@company.com")
                .phone("9999999999")
                .department("IT")
                .designation("Dev")
                .salary(BigDecimal.valueOf(50000))
                .hireDate(LocalDate.now())
                .isActive(true)
                .deleted(false)
                .build();

        Employee saved = employeeRepository.save(e);
        assertNotNull(saved.getId());
    }
}
