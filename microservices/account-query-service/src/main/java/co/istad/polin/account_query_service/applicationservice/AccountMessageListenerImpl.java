package co.istad.polin.account_query_service.applicationservice;

import co.istad.polin.account_query_service.applicationservice.mapper.AccountAppDataMapper;
import co.istad.polin.account_query_service.applicationservice.ports.input.message.listener.AccountMessageListener;
import co.istad.polin.account_query_service.applicationservice.ports.output.repository.AccountQueryRepository;
import co.istad.polin.account_query_service.domain.entity.Account;
import co.istad.polin.common.domain.valueobject.event.AccountCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountMessageListenerImpl implements AccountMessageListener {

    private final AccountQueryRepository accountQueryRepository;
    private final AccountAppDataMapper accountAppDataMapper;

    @Override
    public void onAccountCreatedEvent(AccountCreatedEvent accountCreatedEvent) {
        Account account = accountAppDataMapper.accountCreatedEventToAccount(accountCreatedEvent);

        accountQueryRepository.save(account)
                .doOnSuccess(data->log.info("Saved account = {} succesfully ",accountCreatedEvent.accountId()));

    }
}
