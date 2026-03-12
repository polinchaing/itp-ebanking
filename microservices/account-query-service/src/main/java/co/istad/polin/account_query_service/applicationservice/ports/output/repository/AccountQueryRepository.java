package co.istad.polin.account_query_service.applicationservice.ports.output.repository;

import co.istad.polin.account_query_service.domain.entity.Account;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AccountQueryRepository {

    // Save Account
    Mono<Account> save (Account account);

    Mono<Account> findById(UUID accountId);

}
