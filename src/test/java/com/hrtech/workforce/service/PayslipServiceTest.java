package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.Payslip;
import com.hrtech.workforce.dto.PayslipDto;
import com.hrtech.workforce.mapper.PayslipMapper;
import com.hrtech.workforce.repository.PayslipRepository;
import com.hrtech.workforce.service.PayslipService;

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
class PayslipServiceTest {

  @Mock private PayslipRepository repository;
  @Mock private PayslipMapper mapper;
  @InjectMocks private PayslipService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Payslip();
    var dto = new PayslipDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
