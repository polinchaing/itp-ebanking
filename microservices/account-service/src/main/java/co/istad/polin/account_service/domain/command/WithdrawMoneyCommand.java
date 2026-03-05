package co.istad.polin.account_service.domain.command;

import co.istad.polin.common.domain.valueobject.AccountId;
import co.istad.polin.common.domain.valueobject.Money;
import co.istad.polin.common.domain.valueobject.TransactionId;
import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Builder
public record WithdrawMoneyCommand(
        @TargetAggregateIdentifier
        AccountId accountId,
        TransactionId transactionId,
        Money amount,
        String remarks
) {
}
