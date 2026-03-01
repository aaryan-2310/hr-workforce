package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.CompanyDto;
import com.hrtech.workforce.service.CompanyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/companys")
@RequiredArgsConstructor
@Tag(name = "Company", description = "Company CRUD operations")
public class CompanyController {

  private final CompanyService service;

  @GetMapping
  @Operation(summary = "List all Company records")
  public Page<CompanyDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Company by ID")
  public ResponseEntity<CompanyDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Company")
  public ResponseEntity<CompanyDto> create(@RequestBody CompanyDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/companys/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Company by ID")
  public ResponseEntity<CompanyDto> update(
      @PathVariable UUID id, @RequestBody CompanyDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Company by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
