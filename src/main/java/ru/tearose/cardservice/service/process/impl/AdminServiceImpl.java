package ru.tearose.cardservice.service.process.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.tearose.cardservice.exception.CardOperationException;
import ru.tearose.cardservice.model.dto.CreateAccountRequestDto;
import ru.tearose.cardservice.model.dto.CreateCardRequestDto;
import ru.tearose.cardservice.model.entity.Account;
import ru.tearose.cardservice.model.entity.Card;
import ru.tearose.cardservice.model.enums.CardStatus;
import ru.tearose.cardservice.service.domain.AccountDomainService;
import ru.tearose.cardservice.service.domain.CardDomainService;
import ru.tearose.cardservice.service.domain.UserDomainService;
import ru.tearose.cardservice.service.generate.CardCvvGenerate;
import ru.tearose.cardservice.service.generate.CardNumberGenerate;
import ru.tearose.cardservice.service.generate.ExpiryDateGenerator;
import ru.tearose.cardservice.service.process.AdminService;
import ru.tearose.cardservice.service.process.UserService;
import ru.tearose.cardservice.service.security.CryptoService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final CryptoService cryptoService;
    private final CardNumberGenerate cardNumberGenerate;
    private final CardCvvGenerate cardCvvGenerate;
    private final ExpiryDateGenerator expiryDateGenerator;
    private final CardDomainService cardDomainService;
    private final UserDomainService userDomainService;
    private final AccountDomainService accountDomainService;

    @Override
    public void deleteCard(UUID cardId) {
        try {
            Card card = cardDomainService.findById(cardId);
            cardDomainService.deleteCard(card);
        } catch (Exception e) {
            log.error("AdminServiceImpl.deleteCard error: ", e);
            throw e;
        }
    }

    @Override
    public void addNewCard(CreateCardRequestDto request) {
        try {
            validateCardRequest(request);

            Account account = accountDomainService.findAccount(request);

            Card newCard = buildCard(request);

            Card card = cardDomainService.save(newCard);
            List<Card> cards = account.getCards();
            cards.add(card);
            accountDomainService.saveAccount(account);
        } catch (Exception e) {
            log.error("AdminServiceImpl.addNewCard error: ", e);
            throw e;
        }
    }


    @Override
    public void activeClientCard(UUID cardId) {
        Card card = cardDomainService.findById(cardId);

        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new CardOperationException("Cannot activate blocked card");
        }

        card.setCardStatus(CardStatus.ACTIVE);
        card.setUpdatedAt(LocalDateTime.now());

        cardDomainService.save(card);

    }

    @Override
    public void addNewAccount(CreateAccountRequestDto request) {
        try {
            Account account = new Account()
                    .setBalance(new BigDecimal("0.00"))
                    .setCurrency(request.getCurrency());

            userDomainService.update(request.getUserId(), account);
        } catch (Exception e) {
            log.error("AdminServiceImpl.addNewAccount error: " + e);
            throw e;
        }
    }


    private void validateCardRequest(CreateCardRequestDto request) {
        if (request.getUserId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (request.getCardType() == null) {
            throw new IllegalArgumentException("Card type is required");
        }
    }

    private Card buildCard(CreateCardRequestDto request) {
        String cardNumber = cardNumberGenerate.generate(request.getCardType());
        String cvv = cardCvvGenerate.generate();
        LocalDate expiryDate = expiryDateGenerator.generate();

        return new Card()
                .setUserId(request.getUserId())
                .setCardType(request.getCardType())
                .setCardholderName(request.getCardholderName())
                .setEncryptCardNumber(cryptoService.encrypt(cardNumber))
                .setEncryptCvv(cryptoService.encrypt(cvv))
                .setExpiryMonth(expiryDate.getMonthValue())
                .setExpiryYear(expiryDate.getYear())
                .setCardStatus(CardStatus.INACTIVE)
                .setCreatedAt(LocalDateTime.now());
    }

}
