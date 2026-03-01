package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.DepartmentDto;
import com.hrtech.workforce.service.DepartmentService;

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
@RequestMapping("/api/departments")
@RequiredArgsConstructor
@Tag(name = "Department", description = "Department CRUD operations")
public class DepartmentController {

  private final DepartmentService service;

  @GetMapping
  @Operation(summary = "List all Department records")
  public Page<DepartmentDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Department by ID")
  public ResponseEntity<DepartmentDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Department")
  public ResponseEntity<DepartmentDto> create(@RequestBody DepartmentDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/departments/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Department by ID")
  public ResponseEntity<DepartmentDto> update(
      @PathVariable UUID id, @RequestBody DepartmentDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Department by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
