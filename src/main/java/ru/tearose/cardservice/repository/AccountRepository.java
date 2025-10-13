package ru.tearose.cardservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.tearose.cardservice.model.entity.Account;

import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {

}
