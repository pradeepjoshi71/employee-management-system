package com.company.ems.controller;

import com.company.ems.dto.request.EmployeeCreateRequestDto;
import com.company.ems.dto.request.EmployeePatchRequestDto;
import com.company.ems.dto.request.EmployeeUpdateRequestDto;
import com.company.ems.dto.response.EmployeeAuditResponseDto;
import com.company.ems.dto.response.EmployeeResponseDto;
import com.company.ems.dto.response.EmployeeStatsResponseDto;
import com.company.ems.service.EmployeeService;
import com.company.ems.util.CsvExportUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Tag(name = "Employee API", description = "Employee Management System APIs")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Operation(summary = "Create employee")
    @PostMapping
    public ResponseEntity<EntityModel<EmployeeResponseDto>> createEmployee(@Valid @RequestBody EmployeeCreateRequestDto dto) {
        EmployeeResponseDto created = employeeService.createEmployee(dto);

        EntityModel<EmployeeResponseDto> model = EntityModel.of(created);
        model.add(linkTo(methodOn(EmployeeController.class).getEmployeeById(created.getId())).withSelfRel());
        model.add(linkTo(methodOn(EmployeeController.class).getAllEmployees(0, 10, "firstName,asc", null, null, null, null)).withRel("employees"));

        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @Operation(summary = "Get employee by ID")
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<EmployeeResponseDto>> getEmployeeById(@PathVariable Long id) {
        EmployeeResponseDto employee = employeeService.getEmployeeById(id);

        EntityModel<EmployeeResponseDto> model = EntityModel.of(employee);
        model.add(linkTo(methodOn(EmployeeController.class).getEmployeeById(id)).withSelfRel());
        model.add(linkTo(methodOn(EmployeeController.class).getEmployeeAudit(id)).withRel("audit"));
        model.add(linkTo(methodOn(EmployeeController.class).softDeleteEmployee(id)).withRel("delete"));

        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Get all employees (Pagination + Sorting + Filters)")
    @GetMapping
    public ResponseEntity<PagedModel<EntityModel<EmployeeResponseDto>>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String designation,
            @RequestParam(required = false) Boolean isActive
    ) {
        Page<EmployeeResponseDto> employees = employeeService.getAllEmployees(page, size, sort, search, department, designation, isActive);

        List<EntityModel<EmployeeResponseDto>> content = employees.getContent().stream().map(emp -> {
            EntityModel<EmployeeResponseDto> model = EntityModel.of(emp);
            model.add(linkTo(methodOn(EmployeeController.class).getEmployeeById(emp.getId())).withSelfRel());
            return model;
        }).toList();

        PagedModel.PageMetadata metadata = new PagedModel.PageMetadata(
                employees.getSize(),
                employees.getNumber(),
                employees.getTotalElements(),
                employees.getTotalPages()
        );

        PagedModel<EntityModel<EmployeeResponseDto>> pagedModel = PagedModel.of(content, metadata);
        pagedModel.add(linkTo(methodOn(EmployeeController.class)
                .getAllEmployees(page, size, sort, search, department, designation, isActive)).withSelfRel());

        return ResponseEntity.ok(pagedModel);
    }

    @Operation(summary = "Advanced search (name, dept, designation)")
    @GetMapping("/search")
    public ResponseEntity<PagedModel<EntityModel<EmployeeResponseDto>>> searchEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String designation,
            @RequestParam(required = false) Boolean isActive
    ) {
        Page<EmployeeResponseDto> result = employeeService.advancedSearch(page, size, sort, search, department, designation, isActive);

        List<EntityModel<EmployeeResponseDto>> content = result.getContent().stream().map(emp -> {
            EntityModel<EmployeeResponseDto> model = EntityModel.of(emp);
            model.add(linkTo(methodOn(EmployeeController.class).getEmployeeById(emp.getId())).withSelfRel());
            return model;
        }).toList();

        PagedModel.PageMetadata metadata = new PagedModel.PageMetadata(
                result.getSize(),
                result.getNumber(),
                result.getTotalElements(),
                result.getTotalPages()
        );

        return ResponseEntity.ok(PagedModel.of(content, metadata));
    }

    @Operation(summary = "Update employee (PUT)")
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<EmployeeResponseDto>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeUpdateRequestDto dto
    ) {
        EmployeeResponseDto updated = employeeService.updateEmployee(id, dto);

        EntityModel<EmployeeResponseDto> model = EntityModel.of(updated);
        model.add(linkTo(methodOn(EmployeeController.class).getEmployeeById(id)).withSelfRel());

        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Partial update employee (PATCH)")
    @PatchMapping("/{id}")
    public ResponseEntity<EntityModel<EmployeeResponseDto>> patchEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeePatchRequestDto dto
    ) {
        EmployeeResponseDto updated = employeeService.patchEmployee(id, dto);

        EntityModel<EmployeeResponseDto> model = EntityModel.of(updated);
        model.add(linkTo(methodOn(EmployeeController.class).getEmployeeById(id)).withSelfRel());

        return ResponseEntity.ok(model);
    }

    @Operation(summary = "Soft delete employee")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDeleteEmployee(@PathVariable Long id) {
        employeeService.softDeleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get audit trail (createdAt, updatedAt, deleted, active)")
    @GetMapping("/{id}/audit")
    public ResponseEntity<EmployeeAuditResponseDto> getEmployeeAudit(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeAudit(id));
    }

    @Operation(summary = "Employee statistics dashboard API")
    @GetMapping("/stats")
    public ResponseEntity<EmployeeStatsResponseDto> stats() {
        return ResponseEntity.ok(employeeService.getEmployeeStats());
    }

    @Operation(summary = "Export employees as CSV")
    @GetMapping(value = "/export", produces = "text/csv")
    public ResponseEntity<byte[]> exportCsv(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String designation,
            @RequestParam(required = false) Boolean isActive
    ) {
        List<EmployeeResponseDto> list = employeeService.exportEmployeesAsList(search, department, designation, isActive);
        String csv = CsvExportUtil.toCsv(list);

        byte[] bytes = csv.getBytes(StandardCharsets.UTF_8);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDisposition(ContentDisposition.attachment().filename("employees.csv").build());

        return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
    }
}
