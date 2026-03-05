package co.istad.polin.customer_service.data.repository;

import co.istad.polin.customer_service.data.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity, UUID> {

    boolean existsByCustomerId(UUID customerId);

    List<CustomerEntity> customerId(UUID uuid);
}