package com.hrtech.workforce.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "performance_reviews")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceReview implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  @Column(name = "goals")
  private String goals;

  @Column(name = "improvements")
  private String improvements;

  @Column(name = "overall_rating", nullable = false)
  private PerformanceReviewOverallRating overallRating;

  @Column(name = "period", nullable = false)
  private String period;

  @Column(name = "review_date", nullable = false)
  private LocalDate reviewDate;

  @Column(name = "salary_increase_percent")
  private BigDecimal salaryIncreasePercent;

  @Column(name = "strengths")
  private String strengths;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "employee_id")
  private Employee employee;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
}
