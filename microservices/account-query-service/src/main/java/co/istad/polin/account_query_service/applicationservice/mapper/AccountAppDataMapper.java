package co.istad.polin.account_query_service.applicationservice.mapper;

import co.istad.polin.account_query_service.applicationservice.dto.AccountQueryResponse;
import co.istad.polin.account_query_service.domain.entity.Account;
import co.istad.polin.common.domain.valueobject.event.AccountCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountAppDataMapper {

    AccountQueryResponse accountToAccountQueryResponse(Account account);

    @Mapping(source = "accountId.value",target = "accountId")
    @Mapping(source = "customerId.value",target = "customerId")
    @Mapping(source = "branchId.value",target="branchId")
    Account accountCreatedEventToAccount(AccountCreatedEvent accountCreatedEvent);

}
