package co.istad.polin.account_service.application.dto.freezeAccount;

import lombok.Builder;

import java.time.ZonedDateTime;
import java.util.UUID;

@Builder
public record FreezeAccountResponse(
        UUID accountId,
        String previousStatus,
        String status,
        String reason,
        String requestBy,
        ZonedDateTime createdAt
) {
}
