package co.istad.polin.customer_service.rest;

import co.istad.polin.common.domain.valueobject.dto.PageResponse;
import co.istad.polin.customer_service.application.CustomerQueryService;
import co.istad.polin.customer_service.application.dto.query.CustomerResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryController {

    private final CustomerQueryService customerQueryService;


    @GetMapping
    public PageResponse getAllCustomer(
            @RequestParam(defaultValue = "0",required = false) int pageNumber,
            @RequestParam(defaultValue = "5",required = false)  int pageSize
    ){

    return customerQueryService.getAllCustomer(pageNumber,pageSize);

    }

    @GetMapping("/{customerId}/history")
    public List<?>getCustomerHistory(@PathVariable UUID customerId){
        return customerQueryService.getCustomerHistory(customerId);
    }

}
