package ru.tearose.cardservice.service.domain;

import lombok.RequiredArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tearose.cardservice.exception.DbNotFoundException;
import ru.tearose.cardservice.model.dto.CreateCardRequestDto;
import ru.tearose.cardservice.model.entity.Account;
import ru.tearose.cardservice.repository.AccountRepository;

@Service
@RequiredArgsConstructor
public class AccountDomainServiceImpl implements AccountDomainService {

    private final AccountRepository repository;

    @Override
    @Transactional
    public Account saveAccount(Account account) {
        return repository.save(account);
    }

    @Override
    @Transactional(readOnly = true)
    public Account findAccount(CreateCardRequestDto request) {
        Account account = repository.findById(request.getAccountId())
                .orElseThrow(() -> new DbNotFoundException("Account not found by id: " + request.getAccountId()));

        Hibernate.initialize(account.getCards());

        return account;
    }
}
