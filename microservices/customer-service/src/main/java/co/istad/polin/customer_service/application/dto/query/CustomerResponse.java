package co.istad.polin.customer_service.application.dto.query;

import co.istad.polin.common.domain.valueobject.CustomerSegmentId;
import co.istad.polin.customer_service.domain.valueobject.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record CustomerResponse (
        UUID customerId,
        @NotNull
        CustomerName name,
        @NotNull
        CustomerEmail email,
        @NotNull
        LocalDate dob,
        @NotNull
        CustomerGender gender,
        @NotNull
        Kyc kyc,
        @NotNull
        Address address,
        @NotBlank
        String phoneNumber,
        @NotNull
        Contact contact,
        @NotNull
        CustomerSegmentResponse customerSegment
){
}
