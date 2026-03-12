package co.istad.polin.account_query_service.message.listener.axonkafka;

import co.istad.polin.account_query_service.applicationservice.ports.input.message.listener.AccountMessageListener;

import co.istad.polin.common.domain.valueobject.event.AccountCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
@ProcessingGroup("account-group")
public class AccountAxonKafkaListener {

    private final AccountMessageListener accountMessageListener;

    @EventHandler
    public void on (AccountCreatedEvent accountCreatedEvent){
        log.info("on AccountCreatedEvent: {}",accountCreatedEvent);
        accountMessageListener.onAccountCreatedEvent(accountCreatedEvent);
    }

}
