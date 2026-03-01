package com.hrtech.workforce.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "payslips")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payslip implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  @Column(name = "currency", nullable = false)
  private String currency;

  @Column(name = "gross_pay", nullable = false)
  private BigDecimal grossPay;

  @Column(name = "net_pay", nullable = false)
  private BigDecimal netPay;

  @Column(name = "other_deductions", nullable = false)
  private BigDecimal otherDeductions;

  @Column(name = "pay_period_end", nullable = false)
  private LocalDate payPeriodEnd;

  @Column(name = "pay_period_start", nullable = false)
  private LocalDate payPeriodStart;

  @Column(name = "payment_date", nullable = false)
  private LocalDate paymentDate;

  @Column(name = "status", nullable = false)
  private PayslipStatus status;

  @Column(name = "tax_deductions", nullable = false)
  private BigDecimal taxDeductions;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "employee_id")
  private Employee employee;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
}
