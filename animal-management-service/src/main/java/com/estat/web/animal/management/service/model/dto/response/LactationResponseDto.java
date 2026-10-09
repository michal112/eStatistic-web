package com.estat.web.animal.management.service.model.dto.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@RequiredArgsConstructor
@Getter
public class LactationResponseDto {
    private final String id;

    private final LocalDate date;

    @Setter
    private Integer number;
}
