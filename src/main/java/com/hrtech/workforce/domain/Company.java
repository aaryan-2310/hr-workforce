package com.hrtech.workforce.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "companys")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "founded_year")
  private Integer foundedYear;

  @Column(name = "industry")
  private String industry;

  @Column(name = "legal_name", nullable = false, unique = true)
  private String legalName;

  @Column(name = "tax_id", nullable = false, unique = true)
  private String taxId;

  @Column(name = "trading_name")
  private String tradingName;

  @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<Department> departments = new java.util.ArrayList<>();

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
}
