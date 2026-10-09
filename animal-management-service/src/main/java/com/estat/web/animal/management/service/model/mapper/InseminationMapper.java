package com.estat.web.animal.management.service.model.mapper;

import com.estat.web.animal.management.service.model.dto.response.InseminationResponseDto;
import com.estat.web.animal.management.service.model.entity.InseminationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = BullMapper.class)
public interface InseminationMapper {

    InseminationResponseDto toDto(InseminationEntity inseminationEntity);
}
