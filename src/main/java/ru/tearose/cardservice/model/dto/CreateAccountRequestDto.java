package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;
import ru.tearose.cardservice.model.enums.Currency;

import java.util.UUID;

@Data
@Accessors(chain = true)
public class CreateAccountRequestDto {

    private UUID userId;

    private Currency currency;
}
