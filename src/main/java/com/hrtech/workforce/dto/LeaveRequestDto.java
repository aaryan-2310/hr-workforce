package com.hrtech.workforce.dto;

import java.time.LocalDate;
import java.util.UUID;
import com.hrtech.workforce.domain.LeaveRequestStatus;
import com.hrtech.workforce.domain.LeaveRequestType;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestDto {

  private java.util.UUID id;
  private LocalDate endDate;
  private String reason;
  private String reviewNotes;
  private LocalDate startDate;
  private LeaveRequestStatus status;
  private LeaveRequestType type;
  private Integer workingDays;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
