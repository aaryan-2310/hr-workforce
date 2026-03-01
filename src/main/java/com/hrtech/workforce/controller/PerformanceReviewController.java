package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.PerformanceReviewDto;
import com.hrtech.workforce.service.PerformanceReviewService;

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
@RequestMapping("/api/performance-reviews")
@RequiredArgsConstructor
@Tag(name = "PerformanceReview", description = "PerformanceReview CRUD operations")
public class PerformanceReviewController {

  private final PerformanceReviewService service;

  @GetMapping
  @Operation(summary = "List all PerformanceReview records")
  public Page<PerformanceReviewDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find PerformanceReview by ID")
  public ResponseEntity<PerformanceReviewDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new PerformanceReview")
  public ResponseEntity<PerformanceReviewDto> create(@RequestBody PerformanceReviewDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/performance-reviews/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update PerformanceReview by ID")
  public ResponseEntity<PerformanceReviewDto> update(
      @PathVariable UUID id, @RequestBody PerformanceReviewDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete PerformanceReview by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
