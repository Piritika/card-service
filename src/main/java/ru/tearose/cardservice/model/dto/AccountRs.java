package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.UUID;

@Data
@Accessors(chain = true)
public class AccountRs {

    private UUID userId;
    private List<ClientAccountDto> accounts;
}
