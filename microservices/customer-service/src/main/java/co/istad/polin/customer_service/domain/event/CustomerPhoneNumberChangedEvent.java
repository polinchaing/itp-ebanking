package co.istad.polin.customer_service.domain.event;

import co.istad.polin.common.domain.valueobject.CustomerId;
import lombok.Builder;

import java.util.UUID;

@Builder
public record CustomerPhoneNumberChangedEvent(
        CustomerId customerId,
        String phoneNumber
){}
