package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.PerformanceReview;
import com.hrtech.workforce.dto.PerformanceReviewDto;
import com.hrtech.workforce.mapper.PerformanceReviewMapper;
import com.hrtech.workforce.repository.PerformanceReviewRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PerformanceReviewService {

  private final PerformanceReviewRepository repository;
  private final PerformanceReviewMapper mapper;

  public Page<PerformanceReviewDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<PerformanceReviewDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public PerformanceReviewDto create(PerformanceReviewDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<PerformanceReviewDto> update(UUID id, PerformanceReviewDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
}
