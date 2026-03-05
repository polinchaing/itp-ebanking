package co.istad.polin.account_service.application.dto.create;

import co.istad.polin.account_service.domain.valueobject.AccountTypeCode;
import co.istad.polin.common.domain.valueobject.BranchId;
import co.istad.polin.common.domain.valueobject.CustomerId;
import co.istad.polin.common.domain.valueobject.Money;

public record CreateAccountRequest(

        String accountNumber,
        String accountHolder,
        CustomerId customerId,
        AccountTypeCode accountTypeCode,
        BranchId branchId,
        Money initialBalance

) {
}