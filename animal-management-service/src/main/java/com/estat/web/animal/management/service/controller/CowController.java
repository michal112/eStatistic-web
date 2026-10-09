package com.estat.web.animal.management.service.controller;

import com.estat.web.animal.management.service.model.dto.response.BullResponseDto;
import com.estat.web.animal.management.service.model.dto.response.CowResponseDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/cows")
public class CowController {

    @GetMapping
    public List<CowResponseDto> getCows() {
        return
    }
}
