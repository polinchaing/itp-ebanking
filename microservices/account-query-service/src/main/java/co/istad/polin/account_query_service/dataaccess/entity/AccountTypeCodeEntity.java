package co.istad.polin.account_query_service.dataaccess.entity;



import co.istad.polin.common.domain.valueobject.AccountTypeCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "accounts_type")
public class AccountTypeCodeEntity {

    @Id
    private UUID accountTypeCodeId;

    private AccountTypeCode accountTypeCode;



}