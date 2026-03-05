package co.istad.polin.customer_service.application;

import co.istad.polin.common.domain.valueobject.dto.PageResponse;
import co.istad.polin.customer_service.application.dto.query.CustomerResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface CustomerQueryService {

    PageResponse getAllCustomer(int pageNumber, int pageSize);

    List<?>getCustomerHistory(UUID customerId);

}
