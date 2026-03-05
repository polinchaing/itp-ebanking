package co.istad.polin.account_service.application.dto.withdraw;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Builder
public record WithdrawMoneyResponse(
        UUID accountId,
        UUID transactionId,
        BigDecimal currentBalance,
        String currency,
        String remarks,
        ZonedDateTime createdAt
) {
}
