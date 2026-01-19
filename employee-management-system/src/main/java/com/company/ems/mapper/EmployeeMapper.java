package com.company.ems.mapper;

import com.company.ems.dto.request.EmployeeCreateRequestDto;
import com.company.ems.dto.request.EmployeePatchRequestDto;
import com.company.ems.dto.request.EmployeeUpdateRequestDto;
import com.company.ems.dto.response.EmployeeAuditResponseDto;
import com.company.ems.dto.response.EmployeeResponseDto;
import com.company.ems.entity.Employee;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeMapper {

    EmployeeResponseDto toResponseDto(Employee employee);

    EmployeeAuditResponseDto toAuditDto(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "isActive", constant = "true")
    @Mapping(target = "deleted", constant = "false")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Employee toEntity(EmployeeCreateRequestDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void patchEntity(EmployeePatchRequestDto dto, @MappingTarget Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employeeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    void updateEntity(EmployeeUpdateRequestDto dto, @MappingTarget Employee employee);
}
