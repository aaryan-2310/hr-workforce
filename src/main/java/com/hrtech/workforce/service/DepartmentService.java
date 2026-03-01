package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.Department;
import com.hrtech.workforce.dto.DepartmentDto;
import com.hrtech.workforce.mapper.DepartmentMapper;
import com.hrtech.workforce.repository.DepartmentRepository;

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
public class DepartmentService {

  private final DepartmentRepository repository;
  private final DepartmentMapper mapper;

  public Page<DepartmentDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<DepartmentDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public DepartmentDto create(DepartmentDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<DepartmentDto> update(UUID id, DepartmentDto dto) {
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
