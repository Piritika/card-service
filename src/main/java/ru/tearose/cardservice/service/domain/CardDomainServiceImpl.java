package ru.tearose.cardservice.service.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tearose.cardservice.exception.CardServiceDbException;
import ru.tearose.cardservice.exception.DbNotFoundException;
import ru.tearose.cardservice.model.entity.Card;
import ru.tearose.cardservice.model.enums.CardStatus;
import ru.tearose.cardservice.repository.CardRepository;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CardDomainServiceImpl implements CardDomainService {

    private final CardRepository repository;
    private final CardRepository cardRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Card> getCards(UUID userId) {
        try {
            return repository.findAllByUserId(userId);
        } catch (Exception e) {
            throw new CardServiceDbException(String.format("getCards error: %s", e.getMessage()));
        }
    }

    @Transactional(readOnly = true)
    public Page<Card> getCards(UUID userId, Pageable pageable) {

        return cardRepository.findByUserId(userId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Card findById(UUID cardId) {
        return cardRepository.findById(cardId)
                .orElseThrow(() -> new DbNotFoundException("Client card not be found"));
    }

    @Override
    @Transactional
    public void blockCard(UUID cardId) {
        Card card = repository.findById(cardId)
                .orElseThrow(() -> new DbNotFoundException("Client card not be found"));
        card.setCardStatus(CardStatus.BLOCKED);
        repository.save(card);
    }

    @Override
    public void deleteCard(Card card) {
        cardRepository.delete(card);
    }

    @Override
    @Transactional
    public Card save(Card card) {

        return cardRepository.save(card);
    }

}
