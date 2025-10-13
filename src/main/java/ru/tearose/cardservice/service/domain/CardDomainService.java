package ru.tearose.cardservice.service.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.tearose.cardservice.model.entity.Card;

import java.util.List;
import java.util.UUID;

public interface CardDomainService {

    List<Card> getCards(UUID userId);

    Card save(Card card);

    Page<Card> getCards(UUID userId, Pageable pageable);

    Card findById(UUID cardId);

    void blockCard(UUID cardId);

    void deleteCard(Card card);
}
