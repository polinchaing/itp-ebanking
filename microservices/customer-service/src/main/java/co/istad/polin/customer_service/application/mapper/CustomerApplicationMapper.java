package co.istad.polin.customer_service.application.mapper;

import co.istad.polin.common.domain.valueobject.CustomerId;
import co.istad.polin.common.domain.valueobject.dto.PageResponse;
import co.istad.polin.customer_service.application.dto.create.CreateCustomerRequest;
import co.istad.polin.customer_service.application.dto.query.CustomerResponse;
import co.istad.polin.customer_service.data.entity.CustomerEntity;
import co.istad.polin.customer_service.data.repository.CustomerRepository;
import co.istad.polin.customer_service.domain.command.CreateCustomerCommand;
import co.istad.polin.customer_service.domain.event.CustomerCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "Spring")
public interface CustomerApplicationMapper {

    CustomerResponse customerEntityToCustomerResponse(CustomerEntity customerEntity);

    CreateCustomerCommand createCustomerRequestToCreateCustomerCommand(CustomerId customerId, CreateCustomerRequest createCustomerRequest);

    @Mapping(source= "customerId.value",target ="customerId")
    CustomerEntity customerCreatedEventToCustomerEntity(CustomerCreatedEvent customerCreatedEvent);

    default PageResponse toPageResponse(Page<CustomerEntity> customerEntityPage) {

        List<CustomerResponse> data = customerEntityPage
                .map(this::customerEntityToCustomerResponse)
                .toList();

        return PageResponse.builder()
                .data(data)
                .pageNumber(customerEntityPage.getNumber())
                .pageSize(customerEntityPage.getSize())
                .totalRecord(customerEntityPage.getTotalPages())
                .totalPage(customerEntityPage.getTotalPages())
                .totalElement(customerEntityPage.getTotalElements())
                .build();
    }


}
