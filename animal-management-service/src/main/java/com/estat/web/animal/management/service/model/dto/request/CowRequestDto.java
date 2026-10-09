package com.estat.web.animal.management.service.model.dto.request;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CowRequestDto(String name, String number, String book, LocalDate birth,
                            UUID fatherId, List<LactationRequestDto> lactations, List<InseminationRequestDto> inseminations,
                            List<EventRequestDto> events) {
}
