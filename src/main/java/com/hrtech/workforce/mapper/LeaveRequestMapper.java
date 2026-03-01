package com.hrtech.workforce.mapper;

import com.hrtech.workforce.domain.LeaveRequest;
import com.hrtech.workforce.dto.LeaveRequestDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LeaveRequestMapper {

  LeaveRequestDto toDto(LeaveRequest entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  LeaveRequest toEntity(LeaveRequestDto dto);
}
