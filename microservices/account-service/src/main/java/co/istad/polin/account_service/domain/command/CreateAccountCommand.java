package co.istad.polin.account_service.domain.command;

import co.istad.polin.account_service.domain.valueobject.AccountTypeCode;
import co.istad.polin.common.domain.valueobject.AccountId;
import co.istad.polin.common.domain.valueobject.BranchId;
import co.istad.polin.common.domain.valueobject.CustomerId;
import co.istad.polin.common.domain.valueobject.Money;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateAccountCommand  (
        @TargetAggregateIdentifier
        AccountId accountId,
        String accountNumber,
        String accountHolder,
        CustomerId customerId,
        AccountTypeCode accountTypeCode,
        BranchId branchId,
        Money initialBalance
){
}
