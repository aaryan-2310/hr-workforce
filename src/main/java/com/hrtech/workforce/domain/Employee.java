package com.hrtech.workforce.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  @Column(name = "base_salary", nullable = false)
  private BigDecimal baseSalary;

  @Column(name = "currency", nullable = false)
  private String currency;

  @Column(name = "date_of_birth", nullable = false)
  private LocalDate dateOfBirth;

  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "employee_number", nullable = false, unique = true)
  private String employeeNumber;

  @Column(name = "employment_type", nullable = false)
  private EmployeeEmploymentType employmentType;

  @Column(name = "first_name", nullable = false)
  private String firstName;

  @Column(name = "gender", nullable = false)
  private EmployeeGender gender;

  @Column(name = "hire_date", nullable = false)
  private LocalDate hireDate;

  @Column(name = "job_title", nullable = false)
  private String jobTitle;

  @Column(name = "last_name", nullable = false)
  private String lastName;

  @Column(name = "phone")
  private String phone;

  @Column(name = "status", nullable = false)
  private EmployeeStatus status;

  @Column(name = "termination_date")
  private LocalDate terminationDate;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "department_id")
  private Department department;

  @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<LeaveRequest> leaveRequests = new java.util.ArrayList<>();

  @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<Payslip> payslips = new java.util.ArrayList<>();

  @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<PerformanceReview> performanceReviews = new java.util.ArrayList<>();

  @Column(name = "deleted", nullable = false)
  @Builder.Default
  private boolean deleted = false;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
}
