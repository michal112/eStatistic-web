package com.estat.web.animal.management.service.service;

import com.estat.web.animal.management.service.model.dto.LactationCreateDto;
import com.estat.web.animal.management.service.model.dto.response.LactationResponseDto;
import com.estat.web.animal.management.service.model.mapper.LactationMapper;
import com.estat.web.animal.management.service.model.repository.LactationEntityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class LactationService {

    private final LactationEntityRepository lactationEntityRepository;

    private final LactationMapper lactationMapper;

    public LactationResponseDto get(String id) {
        var reference = lactationEntityRepository.getReferenceById(UUID.fromString(id));
        log.info("get lactation reference with id: {}", reference.getId());
        return lactationMapper.toDto(reference);
    }

    public String save(LactationCreateDto lactationCreateDto) {
        var entity = lactationMapper.toEntity(lactationCreateDto);
        var createdEntity = lactationEntityRepository.save(entity);
        log.info("saved lactation entity with id: {}", createdEntity.getId());
        return createdEntity.getId().toString();
    }
}
