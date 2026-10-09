package com.estat.web.animal.management.service.service;

import com.estat.web.animal.management.service.model.dto.request.CowRequestDto;
import com.estat.web.animal.management.service.model.dto.response.CowResponseDto;
import com.estat.web.animal.management.service.model.mapper.CowMapper;
import com.estat.web.animal.management.service.model.repository.CowEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CowService {

    private CowEntityRepository cowEntityRepository;

    private CowMapper cowMapper;

    public List<CowResponseDto> getCows() {
        PageRequest pageRequest = PageRequest.of(0, 10);
        return cowEntityRepository.findAll(pageRequest).stream()
                .map(cowEntity -> cowMapper.toDto(cowEntity))
                .toList();
    }

    public CowResponseDto createCow(CowRequestDto cowRequest) {
        cowMapper
    }
}
