package co.istad.polin.customer_service.application;

import co.istad.polin.common.domain.valueobject.dto.PageResponse;
import co.istad.polin.customer_service.application.dto.query.CustomerResponse;
import co.istad.polin.customer_service.application.projection.GetCustomerQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.axonframework.messaging.Message;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerQueryServiceImpl implements CustomerQueryService{

    private final QueryGateway queryGateway;
    private final EventStore eventStore;

    @Override
    public PageResponse getAllCustomer(int pageNumber, int pageSize) {
        GetCustomerQuery getCustomerQuery = new GetCustomerQuery(pageNumber,pageSize);

        getCustomerQuery.setPageNumber(pageNumber);
        getCustomerQuery.setPageSize(pageSize);

        return queryGateway
                .query(getCustomerQuery, ResponseTypes.instanceOf(PageResponse.class))
                .join();
    }

    @Override
    public List<?> getCustomerHistory(UUID customerId) {
        return eventStore.readEvents(customerId.toString())
                .asStream()
                .map(Message::getPayload)
                .toList();
    }

}
