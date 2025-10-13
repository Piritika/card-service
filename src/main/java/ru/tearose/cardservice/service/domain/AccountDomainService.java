package ru.tearose.cardservice.service.domain;

import ru.tearose.cardservice.model.dto.CreateCardRequestDto;
import ru.tearose.cardservice.model.entity.Account;

public interface AccountDomainService {

    Account saveAccount(Account account);

    Account findAccount(CreateCardRequestDto request);
}
