package com.hrtech.workforce.mapper;

import com.hrtech.workforce.domain.JobPosting;
import com.hrtech.workforce.dto.JobPostingDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface JobPostingMapper {

  JobPostingDto toDto(JobPosting entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  JobPosting toEntity(JobPostingDto dto);
}
