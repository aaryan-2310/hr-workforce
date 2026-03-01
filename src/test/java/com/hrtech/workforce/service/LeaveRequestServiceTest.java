package com.hrtech.workforce.service;

import com.hrtech.workforce.domain.LeaveRequest;
import com.hrtech.workforce.dto.LeaveRequestDto;
import com.hrtech.workforce.mapper.LeaveRequestMapper;
import com.hrtech.workforce.repository.LeaveRequestRepository;
import com.hrtech.workforce.service.LeaveRequestService;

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
class LeaveRequestServiceTest {

  @Mock private LeaveRequestRepository repository;
  @Mock private LeaveRequestMapper mapper;
  @InjectMocks private LeaveRequestService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new LeaveRequest();
    var dto = new LeaveRequestDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
