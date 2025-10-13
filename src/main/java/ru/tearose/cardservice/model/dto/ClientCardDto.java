package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;
import ru.tearose.cardservice.model.enums.CardStatus;
import ru.tearose.cardservice.model.enums.CardType;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Accessors(chain = true)
public class ClientCardDto {

    private UUID id;

    private String cardNumber;

    private String cvv;

    private Integer expiryMonth;

    private Integer expiryYear;

    private CardType cardType;

    private CardStatus cardStatus;

    private String cardholderName;
}
