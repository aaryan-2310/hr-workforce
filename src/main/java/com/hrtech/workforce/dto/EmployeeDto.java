package com.hrtech.workforce.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.hrtech.workforce.domain.EmployeeEmploymentType;
import com.hrtech.workforce.domain.EmployeeGender;
import com.hrtech.workforce.domain.EmployeeStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

  private java.util.UUID id;
  private BigDecimal baseSalary;
  private String currency;
  private LocalDate dateOfBirth;
  private String email;
  private String employeeNumber;
  private EmployeeEmploymentType employmentType;
  private String firstName;
  private EmployeeGender gender;
  private LocalDate hireDate;
  private String jobTitle;
  private String lastName;
  private String phone;
  private EmployeeStatus status;
  private LocalDate terminationDate;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
