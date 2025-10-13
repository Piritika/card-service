package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class RegisterRequest {

    private String firstName;
    private String lastName;
    private String middleName;
    private String email;
    private String password;
}
