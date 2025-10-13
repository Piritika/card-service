package ru.tearose.cardservice.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import ru.tearose.cardservice.model.dto.CardsRs;
import ru.tearose.cardservice.model.dto.ClientCardDto;
import ru.tearose.cardservice.model.dto.PaginationInfo;
import ru.tearose.cardservice.model.entity.Card;
import ru.tearose.cardservice.service.security.CryptoService;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CardMapperImpl implements CardMapper {

    private final CryptoService cryptoService;

    @Override
    public Card mapToCard(ClientCardDto clientCardDto) {
        return new Card()
                .setId(clientCardDto.getId())
                .setEncryptCardNumber(cryptoService.encrypt(clientCardDto.getCardNumber()))
                .setEncryptCvv(cryptoService.encrypt(clientCardDto.getCvv()))
                .setExpiryMonth(clientCardDto.getExpiryMonth())
                .setExpiryYear(clientCardDto.getExpiryYear())
                .setCardType(clientCardDto.getCardType())
                .setCardStatus(clientCardDto.getCardStatus())
                .setCardholderName(clientCardDto.getCardholderName());
    }

    @Override
    public ClientCardDto mapToClientCard(Card card) {
        String cardNumber = cryptoService.decrypt(card.getEncryptCardNumber());
        String cvv = cryptoService.decrypt(card.getEncryptCvv());
        return new ClientCardDto()
                .setId(card.getId())
                .setCardNumber(maskingCardNumber(cardNumber))
                .setCvv(maskingCvv(cvv))
                .setExpiryMonth(card.getExpiryMonth())
                .setExpiryYear(card.getExpiryYear())
                .setCardType(card.getCardType())
                .setCardStatus(card.getCardStatus())
                .setCardholderName(card.getCardholderName());
    }

    @Override
    public CardsRs mapToCardsRs(List<Card> cardList) {
        return new CardsRs()
                .setCards(createCards(cardList));

    }
    public CardsRs mapToCardsRs(Page<Card> cardPage) {
        List<ClientCardDto> clientCards = cardPage.getContent().stream()
                .map(this::mapToClientCard)
                .collect(Collectors.toList());

        CardsRs response = new CardsRs();
        response.setCards(clientCards);
        response.setPagination(PaginationInfo.of(cardPage));

        return response;
    }

    private PaginationInfo createDefaultPagination(int totalElements) {
        PaginationInfo info = new PaginationInfo();
        info.setCurrentPage(0);
        info.setTotalPages(1);
        info.setTotalElements(totalElements);
        info.setPageSize(totalElements);
        info.setFirst(true);
        info.setLast(true);
        return info;
    }

    private List<ClientCardDto> createCards(List<Card> cardList) {
        return cardList.stream()
                .map(this::mapToClientCard)
                .toList();
    }

    private String maskingCardNumber(String cardNumber) {
        String body = cardNumber.substring(0, cardNumber.length() - 4);
        String last4 = cardNumber.substring(cardNumber.length() - 4);

        String maskedBody = body.replaceAll("\\d", "*");

        return maskedBody + last4;
    }

    private String maskingCvv(String cvv) {
        return cvv.replaceAll("\\d", "*");
    }
}
