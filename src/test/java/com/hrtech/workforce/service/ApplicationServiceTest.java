package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.Application;
import com.hrtech.workforce.dto.ApplicationDto;
import com.hrtech.workforce.mapper.ApplicationMapper;
import com.hrtech.workforce.repository.ApplicationRepository;
import com.hrtech.workforce.service.ApplicationService;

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
class ApplicationServiceTest {

  @Mock private ApplicationRepository repository;
  @Mock private ApplicationMapper mapper;
  @InjectMocks private ApplicationService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Application();
    var dto = new ApplicationDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
