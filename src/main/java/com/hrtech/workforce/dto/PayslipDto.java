package com.hrtech.workforce.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import com.hrtech.workforce.domain.PayslipStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PayslipDto {

  private java.util.UUID id;
  private String currency;
  private BigDecimal grossPay;
  private BigDecimal netPay;
  private BigDecimal otherDeductions;
  private LocalDate payPeriodEnd;
  private LocalDate payPeriodStart;
  private LocalDate paymentDate;
  private PayslipStatus status;
  private BigDecimal taxDeductions;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
