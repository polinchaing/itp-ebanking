package co.istad.polin.account_query_service.applicationservice.ports.input.service;

import co.istad.polin.account_query_service.applicationservice.dto.AccountQueryResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AccountQueryService {

    Mono<AccountQueryResponse>getByAccountId(UUID accountId);

}
