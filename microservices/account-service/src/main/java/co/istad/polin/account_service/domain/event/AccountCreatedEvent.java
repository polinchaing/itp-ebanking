package co.istad.polin.account_service.domain.event;

import co.istad.polin.account_service.domain.valueobject.AccountTypeCode;
import co.istad.polin.common.domain.valueobject.AccountId;
import co.istad.polin.common.domain.valueobject.BranchId;
import co.istad.polin.common.domain.valueobject.CustomerId;
import co.istad.polin.common.domain.valueobject.Money;
import lombok.Builder;

import java.time.ZonedDateTime;

@Builder
public record AccountCreatedEvent
        ( AccountId accountId,
                String accountNumber,
                String accountHolder,
                CustomerId customerId,
                AccountTypeCode accountTypeCode,
                BranchId branchId,
                Money initialBalance,
                ZonedDateTime createdAt,
                String createdBy){
}
