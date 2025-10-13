package ru.tearose.cardservice.service.process;

import ru.tearose.cardservice.model.dto.CreateAccountRequestDto;
import ru.tearose.cardservice.model.dto.CreateCardRequestDto;

import java.util.UUID;

public interface AdminService {

    void deleteCard (UUID cardId);

    void addNewCard(CreateCardRequestDto request);

    void activeClientCard(UUID clientCardId);

    void addNewAccount(CreateAccountRequestDto request);

}
