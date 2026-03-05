package co.istad.polin.account_service.application;

import co.istad.polin.account_service.application.dto.create.CreateAccountRequest;
import co.istad.polin.account_service.application.dto.create.CreateAccountResponse;
import co.istad.polin.account_service.application.dto.deposit.DepositMoneyRequest;
import co.istad.polin.account_service.application.dto.deposit.DepositMoneyResponse;
import co.istad.polin.account_service.application.dto.freezeAccount.FreezeAccountRequest;
import co.istad.polin.account_service.application.dto.freezeAccount.FreezeAccountResponse;
import co.istad.polin.account_service.application.dto.withdraw.WithdrawMoneyRequest;
import co.istad.polin.account_service.application.dto.withdraw.WithdrawMoneyResponse;

import java.util.UUID;

public interface AccountService {

    CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);

    DepositMoneyResponse depositMoney(UUID accountId, DepositMoneyRequest depositMoneyRequest);

    WithdrawMoneyResponse withdrawMoney(UUID accountId, WithdrawMoneyRequest withdrawMoneyRequest );

    FreezeAccountResponse freezeAccount(UUID accountId, FreezeAccountRequest freezeAccountRequest);

}
