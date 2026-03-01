package com.hrtech.workforce.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {

  private java.util.UUID id;
  private Boolean active;
  private BigDecimal budget;
  private String code;
  private String costCenter;
  private String name;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
