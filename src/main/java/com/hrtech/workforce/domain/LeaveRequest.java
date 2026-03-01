package com.hrtech.workforce.domain;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "leave_requests")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequest implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  @Column(name = "end_date", nullable = false)
  private LocalDate endDate;

  @Column(name = "reason")
  private String reason;

  @Column(name = "review_notes")
  private String reviewNotes;

  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;

  @Column(name = "status", nullable = false)
  private LeaveRequestStatus status;

  @Column(name = "type", nullable = false)
  private LeaveRequestType type;

  @Column(name = "working_days", nullable = false)
  private Integer workingDays;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "employee_id")
  private Employee employee;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
}
