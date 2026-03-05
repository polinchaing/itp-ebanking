package co.istad.polin.account_service.domain.command;

import co.istad.polin.common.domain.valueobject.AccountId;
import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Builder
public record FreezeAccountCommand(
        @TargetAggregateIdentifier
        AccountId accountId,
        String remarks,
        String requestedBy
) {
}
