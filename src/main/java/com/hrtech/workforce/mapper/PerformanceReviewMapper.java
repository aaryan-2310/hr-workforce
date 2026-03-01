package com.hrtech.workforce.mapper;

import com.hrtech.workforce.domain.PerformanceReview;
import com.hrtech.workforce.dto.PerformanceReviewDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PerformanceReviewMapper {

  PerformanceReviewDto toDto(PerformanceReview entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  PerformanceReview toEntity(PerformanceReviewDto dto);
}
