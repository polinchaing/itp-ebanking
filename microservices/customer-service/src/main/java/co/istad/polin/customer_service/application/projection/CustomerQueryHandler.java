package co.istad.polin.customer_service.application.projection;

import co.istad.polin.common.domain.valueobject.dto.PageResponse;
import co.istad.polin.customer_service.application.dto.query.CustomerResponse;
import co.istad.polin.customer_service.application.mapper.CustomerApplicationMapper;
import co.istad.polin.customer_service.data.entity.CustomerEntity;
import co.istad.polin.customer_service.data.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;



@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;
    private final CustomerApplicationMapper customerApplicationMapper;

    @QueryHandler
    public PageResponse handle(GetCustomerQuery getCustomerQuery) {

        Pageable pageable = PageRequest.of(
                getCustomerQuery.getPageNumber(),
                getCustomerQuery.getPageSize(),
                Sort.by(Sort.Direction.DESC, "dob")
        );

        Page<CustomerEntity> customerEntityPage = customerRepository.findAll(pageable);

        return customerApplicationMapper.toPageResponse(customerEntityPage);
    }


}
