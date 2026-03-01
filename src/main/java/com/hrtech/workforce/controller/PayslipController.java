package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.PayslipDto;
import com.hrtech.workforce.service.PayslipService;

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
@RequestMapping("/api/payslips")
@RequiredArgsConstructor
@Tag(name = "Payslip", description = "Payslip CRUD operations")
public class PayslipController {

  private final PayslipService service;

  @GetMapping
  @Operation(summary = "List all Payslip records")
  public Page<PayslipDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Payslip by ID")
  public ResponseEntity<PayslipDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Payslip")
  public ResponseEntity<PayslipDto> create(@RequestBody PayslipDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/payslips/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Payslip by ID")
  public ResponseEntity<PayslipDto> update(
      @PathVariable UUID id, @RequestBody PayslipDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Payslip by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
