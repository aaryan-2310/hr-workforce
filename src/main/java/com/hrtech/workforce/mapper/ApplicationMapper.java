package com.hrtech.workforce.mapper;

import com.hrtech.workforce.domain.Application;
import com.hrtech.workforce.dto.ApplicationDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ApplicationMapper {

  ApplicationDto toDto(Application entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Application toEntity(ApplicationDto dto);
}
