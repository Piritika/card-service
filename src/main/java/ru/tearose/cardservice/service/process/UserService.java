package ru.tearose.cardservice.service.process;

import org.springframework.security.core.userdetails.UserDetailsService;
import ru.tearose.cardservice.model.dto.AccountRs;
import ru.tearose.cardservice.model.dto.BalanceRs;
import ru.tearose.cardservice.model.dto.CardsRs;
import ru.tearose.cardservice.model.dto.TransferRequest;

import java.math.BigDecimal;
import java.util.UUID;

public interface UserService {

    UserDetailsService userDetailsService();

    CardsRs getAllCards(UUID userId);

    CardsRs getAllCards(UUID userId, int page, int size, String sortBy, String direction);

    void transferUserMoney(TransferRequest request);

    BalanceRs checkUserBalance(UUID accountId);

    void requestBlock(UUID cardId);

    AccountRs getAccounts(UUID userId);

    void blockUserCard(UUID cardId);
}
