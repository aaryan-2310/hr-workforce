package com.hrtech.workforce.mapper;

import com.hrtech.workforce.domain.Payslip;
import com.hrtech.workforce.dto.PayslipDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PayslipMapper {

  PayslipDto toDto(Payslip entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Payslip toEntity(PayslipDto dto);
}
