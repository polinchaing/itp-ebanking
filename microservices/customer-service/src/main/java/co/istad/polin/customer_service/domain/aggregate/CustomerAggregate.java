package co.istad.polin.customer_service.domain.aggregate;

import co.istad.polin.common.domain.valueobject.CustomerId;
import co.istad.polin.common.domain.valueobject.CustomerSegmentId;
import co.istad.polin.customer_service.domain.command.ChangePhoneNumberCommand;
import co.istad.polin.customer_service.domain.command.CreateCustomerCommand;
import co.istad.polin.customer_service.domain.event.CustomerCreatedEvent;
import co.istad.polin.customer_service.domain.event.CustomerPhoneNumberChangedEvent;
import co.istad.polin.customer_service.domain.valueobject.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Aggregate(snapshotTriggerDefinition = "customerSnapshotTriggerDefinition")
@NoArgsConstructor
@Getter
@EqualsAndHashCode
public class CustomerAggregate {

    @AggregateIdentifier
    private CustomerId customerId;

    private CustomerName name;
    private CustomerEmail email;
    private CustomerGender gender;
    private LocalDate dob;
    private Kyc kyc;
    private Address address;
    private Contact contact;
    private CustomerSegmentId customerSegmentId;
    private String phoneNumber;

    // Domain Logic for Creating Customer
    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand createCustomerCommand){

        // Perform Domain Logic
        // Validate Email
        // Validate Phone Number

        // Publish Event -> CustomerCreateEvent
        CustomerCreatedEvent customerCreatedEvent =
                CustomerCreatedEvent.builder()
                        .customerId(createCustomerCommand.customerId())
                        .name(createCustomerCommand.name())
                        .email(createCustomerCommand.email())
                        .gender(createCustomerCommand.gender())
                        .dob(createCustomerCommand.dob())
                        .kyc(createCustomerCommand.kyc())
                        .address(createCustomerCommand.address())
                        .contact(createCustomerCommand.contact())
                        .customerSegmentId(createCustomerCommand.customerSegmentId())
                        .phoneNumber(createCustomerCommand.phoneNumber())
                        .build();

        AggregateLifecycle.apply(customerCreatedEvent);

    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent customerCreatedEvent){
        this.customerId = customerCreatedEvent.customerId();
        this.name = customerCreatedEvent.name();
        this.email= customerCreatedEvent.email();
        this.gender = customerCreatedEvent.gender();
        this.dob = customerCreatedEvent.dob();
        this.kyc = customerCreatedEvent.kyc();
        this.address = customerCreatedEvent.address();
        this.contact = customerCreatedEvent.contact();
        this.customerSegmentId = customerCreatedEvent.customerSegmentId();
        this.phoneNumber= customerCreatedEvent.phoneNumber();
    }

    @CommandHandler
    public void handle(ChangePhoneNumberCommand changePhoneNumberCommand){
        CustomerPhoneNumberChangedEvent customerPhoneNumberChangedEvent =
                CustomerPhoneNumberChangedEvent.builder()
                        .customerId(changePhoneNumberCommand.customerId())
                        .phoneNumber(changePhoneNumberCommand.phoneNumber())
                        .build();

        AggregateLifecycle.apply(customerPhoneNumberChangedEvent);
    }

    @EventSourcingHandler
    public void on(CustomerPhoneNumberChangedEvent customerPhoneNumberChangedEvent){
        this.customerId = customerPhoneNumberChangedEvent.customerId();
        this.phoneNumber = customerPhoneNumberChangedEvent.phoneNumber();
    }

    private List<String> failureMessages;

}

