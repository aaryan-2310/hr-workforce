package com.hrtech.workforce.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDto {

  private java.util.UUID id;
  private Boolean active;
  private Integer foundedYear;
  private String industry;
  private String legalName;
  private String taxId;
  private String tradingName;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
