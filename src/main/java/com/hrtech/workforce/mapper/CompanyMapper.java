package com.hrtech.workforce.mapper;

import com.hrtech.workforce.domain.Company;
import com.hrtech.workforce.dto.CompanyDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CompanyMapper {

  CompanyDto toDto(Company entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Company toEntity(CompanyDto dto);
}
