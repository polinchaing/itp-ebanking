package co.istad.polin.account_service.domain.exception;

import co.istad.polin.common.domain.valueobject.exception.DomainException;

public class AccountDomainException extends DomainException {
    public AccountDomainException(String message) {
        super(message);
    }

    public AccountDomainException(String message, Throwable throwable) {
        super(message, throwable);
    }

}