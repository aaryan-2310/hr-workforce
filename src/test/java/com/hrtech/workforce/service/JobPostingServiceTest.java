package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.JobPosting;
import com.hrtech.workforce.dto.JobPostingDto;
import com.hrtech.workforce.mapper.JobPostingMapper;
import com.hrtech.workforce.repository.JobPostingRepository;
import com.hrtech.workforce.service.JobPostingService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobPostingServiceTest {

  @Mock private JobPostingRepository repository;
  @Mock private JobPostingMapper mapper;
  @InjectMocks private JobPostingService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new JobPosting();
    var dto = new JobPostingDto();
    when(repository.findAllByDeletedFalse(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
