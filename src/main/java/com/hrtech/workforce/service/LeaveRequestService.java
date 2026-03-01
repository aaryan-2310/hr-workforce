package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.LeaveRequest;
import com.hrtech.workforce.dto.LeaveRequestDto;
import com.hrtech.workforce.mapper.LeaveRequestMapper;
import com.hrtech.workforce.repository.LeaveRequestRepository;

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
public class LeaveRequestService {

  private final LeaveRequestRepository repository;
  private final LeaveRequestMapper mapper;

  public Page<LeaveRequestDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<LeaveRequestDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public LeaveRequestDto create(LeaveRequestDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<LeaveRequestDto> update(UUID id, LeaveRequestDto dto) {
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
