package com.hrtech.workforce.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import com.hrtech.workforce.domain.ApplicationStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDto {

  private java.util.UUID id;
  private String applicantEmail;
  private String applicantName;
  private LocalDateTime appliedAt;
  private String coverLetter;
  private String notes;
  private String resumeUrl;
  private ApplicationStatus status;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
