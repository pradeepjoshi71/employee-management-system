package com.company.ems.mapper;

import com.company.ems.dto.request.EmployeeCreateRequestDto;
import com.company.ems.dto.request.EmployeePatchRequestDto;
import com.company.ems.dto.request.EmployeeUpdateRequestDto;
import com.company.ems.dto.response.EmployeeAuditResponseDto;
import com.company.ems.dto.response.EmployeeResponseDto;
import com.company.ems.entity.Employee;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-19T14:30:59+0530",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.7 (Ubuntu)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public EmployeeResponseDto toResponseDto(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeResponseDto.EmployeeResponseDtoBuilder employeeResponseDto = EmployeeResponseDto.builder();

        employeeResponseDto.id( employee.getId() );
        employeeResponseDto.employeeId( employee.getEmployeeId() );
        employeeResponseDto.firstName( employee.getFirstName() );
        employeeResponseDto.lastName( employee.getLastName() );
        employeeResponseDto.email( employee.getEmail() );
        employeeResponseDto.phone( employee.getPhone() );
        employeeResponseDto.department( employee.getDepartment() );
        employeeResponseDto.designation( employee.getDesignation() );
        employeeResponseDto.salary( employee.getSalary() );
        employeeResponseDto.hireDate( employee.getHireDate() );
        employeeResponseDto.isActive( employee.getIsActive() );
        employeeResponseDto.createdAt( employee.getCreatedAt() );
        employeeResponseDto.updatedAt( employee.getUpdatedAt() );

        return employeeResponseDto.build();
    }

    @Override
    public EmployeeAuditResponseDto toAuditDto(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeAuditResponseDto.EmployeeAuditResponseDtoBuilder employeeAuditResponseDto = EmployeeAuditResponseDto.builder();

        employeeAuditResponseDto.id( employee.getId() );
        employeeAuditResponseDto.employeeId( employee.getEmployeeId() );
        employeeAuditResponseDto.deleted( employee.getDeleted() );
        employeeAuditResponseDto.isActive( employee.getIsActive() );
        employeeAuditResponseDto.createdAt( employee.getCreatedAt() );
        employeeAuditResponseDto.updatedAt( employee.getUpdatedAt() );

        return employeeAuditResponseDto.build();
    }

    @Override
    public Employee toEntity(EmployeeCreateRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.builder();

        employee.firstName( dto.getFirstName() );
        employee.lastName( dto.getLastName() );
        employee.email( dto.getEmail() );
        employee.phone( dto.getPhone() );
        employee.department( dto.getDepartment() );
        employee.designation( dto.getDesignation() );
        employee.salary( dto.getSalary() );
        employee.hireDate( dto.getHireDate() );

        employee.isActive( true );
        employee.deleted( false );

        return employee.build();
    }

    @Override
    public void patchEntity(EmployeePatchRequestDto dto, Employee employee) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getFirstName() != null ) {
            employee.setFirstName( dto.getFirstName() );
        }
        if ( dto.getLastName() != null ) {
            employee.setLastName( dto.getLastName() );
        }
        if ( dto.getEmail() != null ) {
            employee.setEmail( dto.getEmail() );
        }
        if ( dto.getPhone() != null ) {
            employee.setPhone( dto.getPhone() );
        }
        if ( dto.getDepartment() != null ) {
            employee.setDepartment( dto.getDepartment() );
        }
        if ( dto.getDesignation() != null ) {
            employee.setDesignation( dto.getDesignation() );
        }
        if ( dto.getSalary() != null ) {
            employee.setSalary( dto.getSalary() );
        }
        if ( dto.getHireDate() != null ) {
            employee.setHireDate( dto.getHireDate() );
        }
        if ( dto.getIsActive() != null ) {
            employee.setIsActive( dto.getIsActive() );
        }
    }

    @Override
    public void updateEntity(EmployeeUpdateRequestDto dto, Employee employee) {
        if ( dto == null ) {
            return;
        }

        employee.setFirstName( dto.getFirstName() );
        employee.setLastName( dto.getLastName() );
        employee.setEmail( dto.getEmail() );
        employee.setPhone( dto.getPhone() );
        employee.setDepartment( dto.getDepartment() );
        employee.setDesignation( dto.getDesignation() );
        employee.setSalary( dto.getSalary() );
        employee.setHireDate( dto.getHireDate() );
        employee.setIsActive( dto.getIsActive() );
    }
}
