package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.ApplicationDto;
import com.hrtech.workforce.service.ApplicationService;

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
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@Tag(name = "Application", description = "Application CRUD operations")
public class ApplicationController {

  private final ApplicationService service;

  @GetMapping
  @Operation(summary = "List all Application records")
  public Page<ApplicationDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Application by ID")
  public ResponseEntity<ApplicationDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Application")
  public ResponseEntity<ApplicationDto> create(@RequestBody ApplicationDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/applications/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Application by ID")
  public ResponseEntity<ApplicationDto> update(
      @PathVariable UUID id, @RequestBody ApplicationDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Application by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
