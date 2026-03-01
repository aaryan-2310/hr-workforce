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
@Table(name = "job_postings")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPosting implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  @Column(name = "closing_date")
  private LocalDate closingDate;

  @Column(name = "currency")
  private String currency;

  @Column(name = "description", nullable = false)
  private String description;

  @Column(name = "employment_type", nullable = false)
  private JobPostingEmploymentType employmentType;

  @Column(name = "location")
  private String location;

  @Column(name = "remote", nullable = false)
  private Boolean remote;

  @Column(name = "requirements")
  private String requirements;

  @Column(name = "salary_max")
  private BigDecimal salaryMax;

  @Column(name = "salary_min")
  private BigDecimal salaryMin;

  @Column(name = "status", nullable = false)
  private JobPostingStatus status;

  @Column(name = "title", nullable = false)
  private String title;

  @OneToMany(mappedBy = "posting", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<Application> applications = new java.util.ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "department_id")
  private Department department;

  @Column(name = "deleted", nullable = false)
  @Builder.Default
  private boolean deleted = false;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
}
