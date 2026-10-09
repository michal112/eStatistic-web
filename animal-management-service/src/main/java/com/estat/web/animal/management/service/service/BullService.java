package com.estat.web.animal.management.service.service;

import com.estat.web.animal.management.service.model.dto.request.BullRequestDto;
import com.estat.web.animal.management.service.model.dto.response.BullResponseDto;
import com.estat.web.animal.management.service.model.dto.BullUpdateDto;
import com.estat.web.animal.management.service.model.mapper.BullMapper;
import com.estat.web.animal.management.service.model.repository.BullEntityRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class BullService {

    private final BullEntityRepository bullEntityRepository;

    private final BullMapper bullMapper;

    public String save(BullRequestDto bullRequestDto) {
        var entity = bullMapper.toEntity(bullRequestDto);
        var createdEntity = bullEntityRepository.save(entity);
        log.info("saved bull entity with id: {}", createdEntity.getId());
        return createdEntity.getId().toString();
    }

    public BullResponseDto get(String id) {
        var reference =  bullEntityRepository.getReferenceById(UUID.fromString(id));
        log.info("get bull reference with id: {}", reference.getId());
        return bullMapper.toDto(reference);
    }

    @Transactional
    public BullResponseDto update(String id, BullUpdateDto bullUpdateDto) {
        var entity = bullEntityRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundException("Bull not found with id " + id));
        bullMapper.updateBull(bullUpdateDto, entity);
        var updatedEntity = bullEntityRepository.save(entity);
        log.info("updated bull with id {}", updatedEntity.getId());
        return bullMapper.toDto(updatedEntity);
    }

    public void delete(String id) {
        bullEntityRepository.deleteById(UUID.fromString(id));
        log.info("deleted bull with id {}", id);
    }
}
