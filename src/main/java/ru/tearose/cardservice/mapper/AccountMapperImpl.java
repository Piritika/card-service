package ru.tearose.cardservice.mapper;

import org.springframework.stereotype.Component;
import ru.tearose.cardservice.model.dto.ClientAccountDto;
import ru.tearose.cardservice.model.entity.Account;

import java.util.List;

@Component
public class AccountMapperImpl implements AccountMapper {

    @Override
    public List<ClientAccountDto> mapToClientAccountDtoList(List<Account> accounts) {
        return accounts.stream()
                .map(account -> new ClientAccountDto()
                        .setId(account.getId())
                        .setBalance(account.getBalance())
                        .setCurrency(account.getCurrency()))
                .toList();
    }
}
