package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;
import ru.tearose.cardservice.model.enums.RoleEnum;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@Accessors(chain = true)
public class ClientDto {

    private UUID id;

    private String firstName;

    private String lastName;

    private String middleName;

    private LocalDate birthDate;

    private String email;

    private String password;

    private RoleEnum roles;

    private List<ClientAccountDto> clientAccountDto;

}

