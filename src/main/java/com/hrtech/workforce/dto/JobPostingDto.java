package com.hrtech.workforce.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.hrtech.workforce.domain.JobPostingEmploymentType;
import com.hrtech.workforce.domain.JobPostingStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPostingDto {

  private java.util.UUID id;
  private LocalDate closingDate;
  private String currency;
  private String description;
  private JobPostingEmploymentType employmentType;
  private String location;
  private Boolean remote;
  private String requirements;
  private BigDecimal salaryMax;
  private BigDecimal salaryMin;
  private JobPostingStatus status;
  private String title;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
