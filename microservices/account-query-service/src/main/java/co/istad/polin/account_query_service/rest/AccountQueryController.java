package co.istad.polin.account_query_service.rest;


import co.istad.polin.account_query_service.applicationservice.dto.AccountQueryResponse;
import co.istad.polin.account_query_service.applicationservice.ports.input.service.AccountQueryService;
import co.istad.polin.account_query_service.domain.entity.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountQueryController {

    private final AccountQueryService accountQueryService;

    @GetMapping("/{accountId}")
    Mono<AccountQueryResponse> getAccountById(@PathVariable UUID accountId){
        return accountQueryService.getByAccountId(accountId);
    }

}
