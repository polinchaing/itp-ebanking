package co.istad.polin.account_service.rest;

import co.istad.polin.account_service.application.AccountService;
import co.istad.polin.account_service.application.dto.create.CreateAccountRequest;
import co.istad.polin.account_service.application.dto.create.CreateAccountResponse;
import co.istad.polin.account_service.application.dto.deposit.DepositMoneyRequest;
import co.istad.polin.account_service.application.dto.deposit.DepositMoneyResponse;
import co.istad.polin.account_service.application.dto.freezeAccount.FreezeAccountRequest;
import co.istad.polin.account_service.application.dto.freezeAccount.FreezeAccountResponse;
import co.istad.polin.account_service.application.dto.withdraw.WithdrawMoneyRequest;
import co.istad.polin.account_service.application.dto.withdraw.WithdrawMoneyResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public CreateAccountResponse createAccount(@RequestBody CreateAccountRequest request) {

        log.info("Create Account Request : {}", request);

        return accountService.createAccount(request);
    }

    @PostMapping("/{accountId}/deposit")
    public DepositMoneyResponse depositMoney(
            @PathVariable UUID accountId,
            @RequestBody DepositMoneyRequest depositMoneyRequest) {
        return accountService.depositMoney(accountId, depositMoneyRequest);
    }

    @PostMapping("/{accountId}/withdraw")
    public WithdrawMoneyResponse depositMoney(
            @PathVariable UUID accountId,
            @RequestBody WithdrawMoneyRequest withdrawMoneyRequest) {
        return accountService.withdrawMoney(accountId, withdrawMoneyRequest);
    }

    @PatchMapping("/{accountId}/freeze")
    public FreezeAccountResponse freezeAccount(
            @PathVariable UUID accountId,
            @RequestBody FreezeAccountRequest request) {
        return accountService.freezeAccount(accountId, request);
    }

}