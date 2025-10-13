package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Accessors(chain = true)
public class BalanceRs {

    private UUID userId;
    private BigDecimal balance;
}
