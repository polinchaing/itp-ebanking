package co.istad.polin.account_service.application.mapper;

import co.istad.polin.account_service.application.dto.create.CreateAccountRequest;
import co.istad.polin.account_service.data.entity.AccountEntity;
import co.istad.polin.account_service.data.entity.BranchEntity;
import co.istad.polin.account_service.domain.command.CreateAccountCommand;
import co.istad.polin.account_service.domain.event.AccountCreatedEvent;
import co.istad.polin.common.domain.valueobject.AccountId;
import co.istad.polin.common.domain.valueobject.BranchId;
import co.istad.polin.common.domain.valueobject.CustomerId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountApplicationMapper {

    CreateAccountCommand CreateAccountRequestToCreateAccountCommand(AccountId accountId, CreateAccountRequest createAccountRequest);


    @Mapping(source = "accountId.value", target = "accountId")
    @Mapping(source = "customerId.value", target = "customerId")
    @Mapping(source = "branchId.value", target = "branchId")
    @Mapping(source = "initialBalance", target = "balance")
    @Mapping(target = "accountType", ignore = true)   // handled manually in listener
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    AccountEntity accountCreateEventToAccountEntity(AccountCreatedEvent accountCreateEvent);

}