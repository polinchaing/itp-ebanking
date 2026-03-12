package co.istad.polin.account_query_service.applicationservice.ports.input.message.listener;

import co.istad.polin.common.domain.valueobject.event.AccountCreatedEvent;


public interface AccountMessageListener {

    void onAccountCreatedEvent (AccountCreatedEvent accountCreatedEvent);

}
