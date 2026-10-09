package com.estat.web.animal.management.service.model.dto.request;

import java.time.LocalDate;

public record InseminationRequestDto(LocalDate date, String bullId) {
}
