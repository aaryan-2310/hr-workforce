package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.Employee;
import com.hrtech.workforce.dto.EmployeeDto;
import com.hrtech.workforce.mapper.EmployeeMapper;
import com.hrtech.workforce.repository.EmployeeRepository;
import com.hrtech.workforce.service.EmployeeService;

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
class EmployeeServiceTest {

  @Mock private EmployeeRepository repository;
  @Mock private EmployeeMapper mapper;
  @InjectMocks private EmployeeService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Employee();
    var dto = new EmployeeDto();
    when(repository.findAllByDeletedFalse(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
