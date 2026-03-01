package com.hrtech.workforce.controller;

import com.hrtech.workforce.dto.JobPostingDto;
import com.hrtech.workforce.service.JobPostingService;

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
@RequestMapping("/api/job-postings")
@RequiredArgsConstructor
@Tag(name = "JobPosting", description = "JobPosting CRUD operations")
public class JobPostingController {

  private final JobPostingService service;

  @GetMapping
  @Operation(summary = "List all JobPosting records")
  public Page<JobPostingDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find JobPosting by ID")
  public ResponseEntity<JobPostingDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new JobPosting")
  public ResponseEntity<JobPostingDto> create(@RequestBody JobPostingDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/job-postings/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update JobPosting by ID")
  public ResponseEntity<JobPostingDto> update(
      @PathVariable UUID id, @RequestBody JobPostingDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete JobPosting by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
