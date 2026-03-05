package co.istad.polin.account_service.application.dto.create;

import co.istad.polin.account_service.domain.valueobject.AccountStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.ZonedDateTime;
import java.util.UUID;

@Builder
public record CreateAccountResponse(
        UUID accountId,
        UUID customerId,
        String message
) {
}