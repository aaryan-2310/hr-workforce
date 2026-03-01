package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.Company;
import com.hrtech.workforce.dto.CompanyDto;
import com.hrtech.workforce.mapper.CompanyMapper;
import com.hrtech.workforce.repository.CompanyRepository;
import com.hrtech.workforce.service.CompanyService;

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
class CompanyServiceTest {

  @Mock private CompanyRepository repository;
  @Mock private CompanyMapper mapper;
  @InjectMocks private CompanyService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Company();
    var dto = new CompanyDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
