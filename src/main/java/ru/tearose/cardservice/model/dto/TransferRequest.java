package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Accessors(chain = true)
public class TransferRequest {

    private UUID userId;
    private UUID accountIdFrom;
    private UUID accountIdTo;
    private BigDecimal amount;
}
