package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.EmployeeDto;
import com.hrtech.workforce.service.EmployeeService;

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
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Tag(name = "Employee", description = "Employee CRUD operations")
public class EmployeeController {

  private final EmployeeService service;

  @GetMapping
  @Operation(summary = "List all Employee records")
  public Page<EmployeeDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Employee by ID")
  public ResponseEntity<EmployeeDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Employee")
  public ResponseEntity<EmployeeDto> create(@RequestBody EmployeeDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/employees/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Employee by ID")
  public ResponseEntity<EmployeeDto> update(
      @PathVariable UUID id, @RequestBody EmployeeDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Employee by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
