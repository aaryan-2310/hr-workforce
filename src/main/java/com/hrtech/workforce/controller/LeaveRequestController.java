package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.LeaveRequestDto;
import com.hrtech.workforce.service.LeaveRequestService;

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
@RequestMapping("/api/leave-requests")
@RequiredArgsConstructor
@Tag(name = "LeaveRequest", description = "LeaveRequest CRUD operations")
public class LeaveRequestController {

  private final LeaveRequestService service;

  @GetMapping
  @Operation(summary = "List all LeaveRequest records")
  public Page<LeaveRequestDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find LeaveRequest by ID")
  public ResponseEntity<LeaveRequestDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new LeaveRequest")
  public ResponseEntity<LeaveRequestDto> create(@RequestBody LeaveRequestDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/leave-requests/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update LeaveRequest by ID")
  public ResponseEntity<LeaveRequestDto> update(
      @PathVariable UUID id, @RequestBody LeaveRequestDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete LeaveRequest by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
