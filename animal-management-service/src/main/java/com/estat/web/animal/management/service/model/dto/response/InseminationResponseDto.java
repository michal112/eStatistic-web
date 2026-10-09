package com.estat.web.animal.management.service.model.dto.response;

import java.time.LocalDate;

public record InseminationResponseDto(String id, LocalDate date, BullResponseDto bull) {
}
