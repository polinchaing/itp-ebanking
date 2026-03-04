package co.istad.polin.customer_service.domain.valueobject;

import java.util.UUID;

public record Contact(
        UUID contactId,
        String type,
        String number
) {
}
