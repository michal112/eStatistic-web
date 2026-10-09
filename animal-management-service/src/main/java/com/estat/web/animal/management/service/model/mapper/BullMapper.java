package com.estat.web.animal.management.service.model.mapper;

import com.estat.web.animal.management.service.model.dto.request.BullRequestDto;
import com.estat.web.animal.management.service.model.dto.response.BullResponseDto;
import com.estat.web.animal.management.service.model.dto.BullUpdateDto;
import com.estat.web.animal.management.service.model.entity.BullEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BullMapper {

    BullEntity toEntity(BullRequestDto bullRequestDto);

    BullResponseDto toDto(BullEntity bullEntity);

    @Mapping(target = "bullEntity.id", ignore = true)
    @Mapping(target = "bullEntity.createdDate", ignore = true)
    void updateBull(BullUpdateDto bullUpdateDto, @MappingTarget BullEntity bullEntity);
}
