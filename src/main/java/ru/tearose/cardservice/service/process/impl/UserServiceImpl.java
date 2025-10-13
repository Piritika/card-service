package ru.tearose.cardservice.service.process.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import ru.tearose.cardservice.exception.CardOperationException;
import ru.tearose.cardservice.mapper.AccountMapper;
import ru.tearose.cardservice.mapper.CardMapper;
import ru.tearose.cardservice.model.dto.*;
import ru.tearose.cardservice.model.entity.Card;
import ru.tearose.cardservice.model.entity.User;
import ru.tearose.cardservice.model.enums.CardStatus;
import ru.tearose.cardservice.service.process.UserService;
import ru.tearose.cardservice.service.domain.BalanceDomainService;
import ru.tearose.cardservice.service.domain.CardDomainService;
import ru.tearose.cardservice.service.domain.UserDomainService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final CardMapper cardMapper;
    private final AccountMapper accountMapper;

    private final CardDomainService cardDomainService;
    private final BalanceDomainService balanceDomainService;
    private final UserDomainService userDomainService;

    @Override
    public UserDetailsService userDetailsService() {
        return userDomainService::findByEmail;
    }

    @Override
    public CardsRs getAllCards(UUID userId) {
        try {
            List<Card> cardList = cardDomainService.getCards(userId);

            return cardMapper.mapToCardsRs(cardList);
        } catch (Exception e) {
            log.error("UserService.getAllCards error: ", e);
            throw e;
        }
    }

    @Override
    public CardsRs getAllCards(UUID userId, int page, int size, String sortBy, String direction) {
        try {
            Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
            Pageable pageable = PageRequest.of(page, size, sort);

            Page<Card> cardPage = cardDomainService.getCards(userId, pageable);

            return cardMapper.mapToCardsRs(cardPage);

        } catch (Exception e) {
            log.error("UserService.getAllCards error: ", e);
            throw e;
        }
    }

    @Override
    public void transferUserMoney(TransferRequest request) {
        try {
            balanceDomainService.changeBalance(request);
        } catch (Exception e) {
            log.error("UserService.transferUserMoney error: ", e);
            throw e;
        }
    }

    @Override
    public BalanceRs checkUserBalance(UUID accountId) {
        try {
            return new BalanceRs()
                    .setBalance(balanceDomainService.getUserBalance(accountId));
        } catch (Exception e) {
            log.error("UserService.checkUserBalance error: ", e);
            throw e;
        }
    }

    @Override
    public void requestBlock(UUID cardId) {
        try {
            cardDomainService.blockCard(cardId);
        } catch (Exception e) {
            log.error("UserService.requestBlock error: ", e);
            throw e;
        }

    }

    @Override
    public AccountRs getAccounts(UUID userId) {
        try {
            User user = userDomainService.findById(userId);
            List<ClientAccountDto> clientAccountDtoList = accountMapper.mapToClientAccountDtoList(user.getAccounts());

            return new AccountRs()
                    .setUserId(userId)
                    .setAccounts(clientAccountDtoList);
        } catch (Exception e) {
            log.error("UserService.getAccounts error: ", e);
            throw e;
        }
    }

    @Override
    public void blockUserCard(UUID cardId) {
        Card card = cardDomainService.findById(cardId);

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new CardOperationException("Card is already blocked");
        }

        card.setCardStatus(CardStatus.BLOCKED);
        card.setUpdatedAt(LocalDateTime.now());

        cardDomainService.save(card);
    }
}
