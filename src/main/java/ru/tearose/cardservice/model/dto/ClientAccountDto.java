package ru.tearose.cardservice.model.dto;

import java.math.BigDecimal;

import java.util.List;
import java.util.UUID;

import lombok.Data;
import lombok.experimental.Accessors;
import ru.tearose.cardservice.model.enums.Currency;

@Data
@Accessors(chain = true)
public class ClientAccountDto {

    private UUID id;

    private BigDecimal balance;

    private Currency currency;
}
