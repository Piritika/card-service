package ru.tearose.cardservice.mapper;

import ru.tearose.cardservice.model.dto.ClientAccountDto;
import ru.tearose.cardservice.model.entity.Account;

import java.util.List;

public interface AccountMapper {

    List<ClientAccountDto> mapToClientAccountDtoList (List<Account> accounts);
}
