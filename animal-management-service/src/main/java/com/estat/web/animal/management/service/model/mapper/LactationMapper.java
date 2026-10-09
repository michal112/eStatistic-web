package com.estat.web.animal.management.service.model.mapper;

import com.estat.web.animal.management.service.model.dto.LactationCreateDto;
import com.estat.web.animal.management.service.model.dto.response.LactationResponseDto;
import com.estat.web.animal.management.service.model.entity.LactationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LactationMapper {

    LactationResponseDto toDto(LactationEntity lactationEntity);

    LactationEntity toEntity(LactationCreateDto lactationCreateDto);
}
