package ru.tearose.cardservice.service.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import ru.tearose.cardservice.exception.CardOperationException;
import ru.tearose.cardservice.exception.CardServiceDbException;
import ru.tearose.cardservice.exception.DbNotFoundException;
import ru.tearose.cardservice.model.dto.TransferRequest;
import ru.tearose.cardservice.model.entity.Account;
import ru.tearose.cardservice.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BalanceDomainServiceImpl implements BalanceDomainService {

    private static final String ACCOUNT_S_NOT_FOUND_MESSAGE = "account %s not found";

    private final AccountRepository repository;

    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void changeBalance(TransferRequest request) {
        log.info("BalanceDomainService.changeBalance");
        try {
            Account from = repository.findById(request.getAccountIdFrom())
                    .orElseThrow(() -> new DbNotFoundException(
                            String.format(ACCOUNT_S_NOT_FOUND_MESSAGE, request.getAccountIdFrom())));

            Account to = repository.findById(request.getAccountIdTo())
                    .orElseThrow(() -> new DbNotFoundException(
                            String.format(ACCOUNT_S_NOT_FOUND_MESSAGE, request.getAccountIdTo())));

            checkBalance(from, request.getAmount());

            BigDecimal balanceFrom = from.getBalance();
            BigDecimal balanceTo = to.getBalance();

            from.setBalance(balanceFrom.subtract(request.getAmount()));
            to.setBalance(balanceTo.add(request.getAmount()));

            repository.save(from);
            repository.save(to);
        } catch (DbNotFoundException | CardOperationException e) {
            throw e;
        } catch (Exception e) {
            throw new CardServiceDbException(String.format("getCards error: %s", e.getMessage()));
        }
    }

    @Override
    public BigDecimal getUserBalance(UUID accountId) {
        log.error("BalanceDomainService.getUserBalance");
        try {
            Optional<Account> clientAccount = Optional.ofNullable(repository.findById(accountId)
                    .orElseThrow(() -> new DbNotFoundException(String.format(ACCOUNT_S_NOT_FOUND_MESSAGE, accountId))));

            BigDecimal balance = clientAccount.get().getBalance();
            return balance;
        } catch (DbNotFoundException e) {
            throw e;
        }
    }

    private void checkBalance(Account accountFrom, BigDecimal amount) {
        if (accountFrom.getBalance().compareTo(amount) < 0) {
            throw new CardOperationException("Insufficient funds");
        }
    }
}
