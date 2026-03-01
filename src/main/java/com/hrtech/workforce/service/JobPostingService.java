package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.JobPosting;
import com.hrtech.workforce.dto.JobPostingDto;
import com.hrtech.workforce.mapper.JobPostingMapper;
import com.hrtech.workforce.repository.JobPostingRepository;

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
public class JobPostingService {

  private final JobPostingRepository repository;
  private final JobPostingMapper mapper;

  public Page<JobPostingDto> findAll(Pageable pageable) {
    
    return repository.findAllByDeletedFalse(pageable).map(mapper::toDto);
  }

  public Optional<JobPostingDto> findById(UUID id) {
    return repository.findByIdAndDeletedFalse(id).map(mapper::toDto);
  }

  @Transactional
  public JobPostingDto create(JobPostingDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<JobPostingDto> update(UUID id, JobPostingDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.findById(id).ifPresent(e -> { e.setDeleted(true); repository.save(e); });
    return true;
  }
}
