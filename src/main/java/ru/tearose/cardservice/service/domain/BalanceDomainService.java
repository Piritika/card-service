package ru.tearose.cardservice.service.domain;

import ru.tearose.cardservice.model.dto.TransferRequest;

import java.math.BigDecimal;
import java.util.UUID;

public interface BalanceDomainService {

    void changeBalance(TransferRequest request);

    BigDecimal getUserBalance(UUID accountId);
}
