package co.istad.polin.common.domain.valueobject.dto;

import lombok.Builder;

import java.time.ZonedDateTime;

@Builder
public record ErrorResponse(
        String status,
        Integer code,
        String message,
        ZonedDateTime timestamp
) {
}
