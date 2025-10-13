package ru.tearose.cardservice.service.domain;

import ru.tearose.cardservice.model.entity.Account;
import ru.tearose.cardservice.model.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserDomainService {

    User save(User user);

    Optional<User> getUserById(UUID userId);

    User findById(UUID userId);

    User findByEmail(String username);

    void update (UUID userId, Account account);
}
