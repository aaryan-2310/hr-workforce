package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.PerformanceReview;
import com.hrtech.workforce.dto.PerformanceReviewDto;
import com.hrtech.workforce.mapper.PerformanceReviewMapper;
import com.hrtech.workforce.repository.PerformanceReviewRepository;
import com.hrtech.workforce.service.PerformanceReviewService;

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
class PerformanceReviewServiceTest {

  @Mock private PerformanceReviewRepository repository;
  @Mock private PerformanceReviewMapper mapper;
  @InjectMocks private PerformanceReviewService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new PerformanceReview();
    var dto = new PerformanceReviewDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
