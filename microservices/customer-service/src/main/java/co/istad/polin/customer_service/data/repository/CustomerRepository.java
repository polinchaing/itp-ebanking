package co.istad.polin.customer_service.data.repository;

import co.istad.polin.common.domain.valueobject.CustomerId;
import co.istad.polin.customer_service.data.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity, UUID> {
}
