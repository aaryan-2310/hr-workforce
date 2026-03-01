package com.hrtech.workforce.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import com.hrtech.workforce.domain.PerformanceReviewOverallRating;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceReviewDto {

  private java.util.UUID id;
  private String goals;
  private String improvements;
  private PerformanceReviewOverallRating overallRating;
  private String period;
  private LocalDate reviewDate;
  private BigDecimal salaryIncreasePercent;
  private String strengths;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
