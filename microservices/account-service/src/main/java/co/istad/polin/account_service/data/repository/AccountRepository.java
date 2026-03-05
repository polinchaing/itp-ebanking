package co.istad.polin.account_service.data.repository;

import co.istad.polin.account_service.data.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountRepository extends JpaRepository<AccountEntity, UUID> {
}
