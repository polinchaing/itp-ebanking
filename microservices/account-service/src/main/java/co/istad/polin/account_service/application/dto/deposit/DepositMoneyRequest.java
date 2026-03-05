package co.istad.polin.account_service.application.dto.deposit;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record DepositMoneyRequest(
        BigDecimal amount,
        String currency,
        String remarks
) {
}
