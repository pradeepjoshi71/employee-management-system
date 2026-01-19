package com.company.ems.dto.request;

import com.company.ems.validation.UniqueEmail;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeCreateRequestDto {

    @NotBlank
    @Size(min = 2, max = 50)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 50)
    private String lastName;

    @NotBlank
    @Email
    @UniqueEmail
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;

    private String department;
    private String designation;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal salary;

    @NotNull
    @PastOrPresent
    private LocalDate hireDate;
}
