package com.estat.web.animal.management.service.model.dto.response;

import java.time.LocalDate;
import java.util.Set;

public record CowResponseDto(String id, String name, String number, String book, LocalDate birth,
                             Set<LactationResponseDto> lactations, Set<InseminationResponseDto> inseminations, BullResponseDto father,
                             Set<EventResponseDto> events) {
}
