package ru.tearose.cardservice.mapper;

import org.springframework.data.domain.Page;
import ru.tearose.cardservice.model.dto.CardsRs;
import ru.tearose.cardservice.model.dto.ClientCardDto;
import ru.tearose.cardservice.model.entity.Card;

import java.util.List;

public interface CardMapper {

    Card mapToCard (ClientCardDto clientCardDto);

    ClientCardDto mapToClientCard (Card card);

    CardsRs mapToCardsRs(List<Card> cardList);

    CardsRs mapToCardsRs(Page<Card> cardPage);
}
