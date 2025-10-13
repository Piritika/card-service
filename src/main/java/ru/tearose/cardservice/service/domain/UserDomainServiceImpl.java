package ru.tearose.cardservice.service.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tearose.cardservice.model.entity.Account;
import ru.tearose.cardservice.model.entity.User;
import ru.tearose.cardservice.repository.AccountRepository;
import ru.tearose.cardservice.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class UserDomainServiceImpl implements UserDomainService {

    private final UserRepository repository;
    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public User save(User user) {
        log.info("start domain service save");

        return repository.saveAndFlush(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserById(UUID userId) {
        log.info("start domain service getUserById");

        return repository.findById(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(UUID userId) {
        User user = repository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        Hibernate.initialize(user.getAccounts());
        user.getAccounts()
                .forEach(acc -> Hibernate.initialize(acc.getCards()));
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public User findByEmail(String username) {
        return repository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Override
    @Transactional
    public void update(UUID userId, Account account) {
        User user = repository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        Hibernate.initialize(user.getAccounts());
        user.getAccounts()
                .forEach(acc -> Hibernate.initialize(acc.getCards()));

        Account newAccount = accountRepository.save(account);
        List<Account> accounts = user.getAccounts();
        accounts.add(newAccount);

        user.setAccounts(accounts);
        repository.save(user);

    }


}
