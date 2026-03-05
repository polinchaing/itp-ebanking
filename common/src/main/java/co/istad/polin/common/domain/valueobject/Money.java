package co.istad.polin.common.domain.valueobject;

import co.istad.polin.common.domain.valueobject.exception.DomainException;

import java.math.BigDecimal;

public record Money(
        BigDecimal amount,
        Currency currency
) {

    public Money add(Money otherAmount){
        checkSameCurrency(otherAmount.currency);
        return new Money(this.amount.add(otherAmount.amount),this.currency);
    }

    public Money subtract(Money otherAmount){
        checkSameCurrency(otherAmount.currency);
        return new Money (this.amount.subtract(otherAmount.amount),this.currency);
    }

    public boolean isLessThan(Money otherAmount){
        checkSameCurrency(otherAmount.currency);
        return this.amount.compareTo(otherAmount.amount)< 0;
    }

    public boolean isLessThanOrEqual(Money otherAmount){
        checkSameCurrency(otherAmount.currency);
        return this.amount.compareTo(otherAmount.amount)<= 0;
    }

    public boolean isGreaterThanOrEqual(Money otherAmount){
        checkSameCurrency(otherAmount.currency);
        return this.amount.compareTo(otherAmount.amount)>= 0;
    }

    public boolean isGreaterThan(Money otherAmount){
        checkSameCurrency(otherAmount.currency);
        return this.amount.compareTo(otherAmount.amount)> 0;
    }

    private void checkSameCurrency(Currency otherCurrency) {
        if(this.currency != otherCurrency){
            throw new DomainException("Currency Type Does not Match !!");
        }
    }

}
