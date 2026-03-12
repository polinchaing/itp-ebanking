package co.istad.polin.account_query_service.dataaccess.mapper;

import co.istad.polin.account_query_service.dataaccess.entity.AccountEntity;
import co.istad.polin.account_query_service.domain.entity.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountDataAccessMapper {

    AccountEntity accountToAccountEntity(Account account);

    Account accountEntityToAccount(AccountEntity accountEntity);

}
