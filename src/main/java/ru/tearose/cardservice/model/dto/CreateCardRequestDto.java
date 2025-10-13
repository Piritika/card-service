package ru.tearose.cardservice.model.dto;

import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;
import ru.tearose.cardservice.model.enums.CardType;
import ru.tearose.cardservice.model.enums.Currency;

import java.util.UUID;

@Data
public class CreateCardRequestDto {
    @NotNull
    private UUID userId;

    private UUID accountId;
    private Currency currency;
    private CardType cardType;
    private String cardholderName;
}
